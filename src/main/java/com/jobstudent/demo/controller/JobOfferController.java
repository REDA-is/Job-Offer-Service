package com.jobstudent.demo.controller;

import com.jobstudent.demo.DTOS.JobOfferDto;
import com.jobstudent.demo.services.JobOfferService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/job-offers")
public class JobOfferController {

    private final JobOfferService service;

    public JobOfferController(JobOfferService service) {
        this.service = service;
    }


    @GetMapping("/{id}")
    public JobOfferDto findOne(@PathVariable UUID id) {
        return service.findOneJobOffer(id);
    }


    @GetMapping
    public List<JobOfferDto> search(
            @RequestParam(name = "query", required = false) String titleRegex,
            @RequestParam(name = "page", defaultValue = "0") int page,
            @RequestParam(name = "size", defaultValue = "20") int size
    ) {
        return service.searchJobOffer(titleRegex, page, size);
    }


    @PostMapping
    public JobOfferDto publish(@RequestBody JobOfferDto newJobOffer) {
        return service.publishJobOffer(newJobOffer);
    }


    @PutMapping("/{id}")
    public JobOfferDto update(@PathVariable UUID id, @RequestBody JobOfferDto dto) {
        JobOfferDto dtoWithPathId = new JobOfferDto(
                id,                       // id (du path)
                dto.title(),              // title
                dto.student(),            // student (UUID)
                dto.owner(),              // CompanyDto owner (doit au moins contenir owner.id)
                dto.startDate(),          // startDate
                dto.endDate(),            // endDate
                dto.startDayTime(),       // startDayTime
                dto.endDayTime(),         // endDayTime
                dto.expirationDays(),     // expirationDays
                dto.creationTimestamp()   // creationTimestamp (souvent ignoré côté update)
        );
        return service.updateJobOffer(dtoWithPathId);
    }

    // 5) Cancel (delete)
    @DeleteMapping("/{id}")
    public void cancel(@PathVariable UUID id) {
        service.cancelJobOffer(id);
    }
}
