package com.jobstudent.demo.services;

import com.jobstudent.demo.DTOS.JobOfferDto;
import com.jobstudent.demo.entities.CompanyEntity;
import com.jobstudent.demo.entities.JobOfferEntity;
import com.jobstudent.demo.repositories.CompanyRepository;
import com.jobstudent.demo.repositories.JobOfferRepository;
import com.jobstudent.demo.Mapper.JobOfferMapper;

import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.UUID;

@Service
@Transactional
public class JobOfferServiceImpl implements JobOfferService {

    private final JobOfferRepository jobOfferRepo;
    private final CompanyRepository companyRepo;
    private final JobOfferMapper mapper;

    public JobOfferServiceImpl(JobOfferRepository jobOfferRepo,
                               CompanyRepository companyRepo,
                               JobOfferMapper mapper) {
        this.jobOfferRepo = jobOfferRepo;
        this.companyRepo = companyRepo;
        this.mapper = mapper;
    }

    @Transactional(readOnly = true)
    @Override
    public JobOfferDto findOneJobOffer(UUID jobOfferId) {
        JobOfferEntity e = jobOfferRepo.findById(jobOfferId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "JobOffer not found"));
        return mapper.toDto(e);
    }

    @Transactional(readOnly = true)
    @Override
    public List<JobOfferDto> searchJobOffer(String titleRegex, int page, int number) {
        Pageable pageable = PageRequest.of(page, number);
        String needle = titleRegex == null ? "" : titleRegex.replace(".*", "").replace("^", "").replace("$", "");
        return jobOfferRepo.findByTitleContainingIgnoreCase(needle, pageable)
                .map(mapper::toDto)
                .getContent();
    }

    @Override
    public JobOfferDto publishJobOffer(JobOfferDto dto) {
        // owner.name requis (clé naturelle)
        if (dto.owner() == null || dto.owner().name() == null || dto.owner().name().isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "owner.name is required");
        }

        // valider l'existence de la Company par son name
        CompanyEntity owner = companyRepo.findById(dto.owner().name())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Company not found"));

        // mapper + poser l'owner
        JobOfferEntity e = mapper.toEntityForCreate(dto);
        e.setOwner(owner);

        return mapper.toDto(jobOfferRepo.save(e));
    }

    @Override
    public JobOfferDto updateJobOffer(JobOfferDto dto) {
        if (dto.id() == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "id is required for update");
        }

        JobOfferEntity existing = jobOfferRepo.findById(dto.id())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "JobOffer not found"));

        // maj des champs simples
        existing.setTitle(dto.title());
        existing.setStudent(dto.student());
        existing.setStartDate(dto.startDate());
        existing.setEndDate(dto.endDate());
        existing.setStartDayTime(dto.startDayTime());
        existing.setEndDayTime(dto.endDayTime());
        existing.setExpirationDays(dto.expirationDays());

        // éventuellement changer la company par son name
        if (dto.owner() != null && dto.owner().name() != null && !dto.owner().name().isBlank()) {
            String newCompanyName = dto.owner().name();
            if (existing.getOwner() == null || !newCompanyName.equals(existing.getOwner().getName())) {
                CompanyEntity owner = companyRepo.findById(newCompanyName)
                        .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Company not found"));
                existing.setOwner(owner);
            }
        }

        return mapper.toDto(jobOfferRepo.save(existing));
    }

    @Override
    public void cancelJobOffer(UUID jobOfferId) {
        if (!jobOfferRepo.existsById(jobOfferId)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "JobOffer not found");
        }
        jobOfferRepo.deleteById(jobOfferId);
    }
}
