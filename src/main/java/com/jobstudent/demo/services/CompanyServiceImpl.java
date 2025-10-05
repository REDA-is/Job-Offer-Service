// services/CompanyServiceImpl.java
package com.jobstudent.demo.services;

import com.jobstudent.demo.DTOS.CompanyDto;
import com.jobstudent.demo.entities.CompanyEntity;
import com.jobstudent.demo.repositories.CompanyRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
@Transactional
public class CompanyServiceImpl implements CompanyService {

    private final CompanyRepository repo;

    public CompanyServiceImpl(CompanyRepository repo) {
        this.repo = repo;
    }

    @Override
    public CompanyDto create(CompanyDto dto) {
        if (dto == null || dto.name() == null || dto.name().isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "name is required");
        }
        if (repo.existsByName(dto.name())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "company already exists");
        }
        CompanyEntity e = new CompanyEntity();
        e.setName(dto.name().trim());           // PK = name
        e.setAddress(dto.address());            // peut être null
        CompanyEntity saved = repo.save(e);
        return new CompanyDto(saved.getName(), saved.getAddress());
    }

    @Transactional(readOnly = true)
    @Override
    public List<CompanyDto> list() {
        return repo.findAll().stream()
                .map(c -> new CompanyDto(c.getName(), c.getAddress()))
                .toList();
    }

    @Transactional(readOnly = true)
    @Override
    public CompanyDto get(String name) {
        CompanyEntity e = repo.findById(name)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Company not found"));
        return new CompanyDto(e.getName(), e.getAddress());
    }

    @Override
    public CompanyDto updateAddress(String name, String newAddress) {
        CompanyEntity e = repo.findById(name)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Company not found"));
        e.setAddress(newAddress);
        CompanyEntity saved = repo.save(e);
        return new CompanyDto(saved.getName(), saved.getAddress());
    }

    @Override
    public void delete(String name) {
        if (!repo.existsById(name)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Company not found");
        }
        repo.deleteById(name);
    }
}
