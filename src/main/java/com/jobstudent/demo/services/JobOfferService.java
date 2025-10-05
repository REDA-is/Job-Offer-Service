package com.jobstudent.demo.services;

import com.jobstudent.demo.DTOS.JobOfferDto;

import java.util.List;
import java.util.UUID;

public interface JobOfferService {
    JobOfferDto findOneJobOffer(UUID jobOfferId);
    List<JobOfferDto> searchJobOffer(String titleRegex, int page, int number);
    JobOfferDto publishJobOffer(JobOfferDto newjobOfferDto);
    JobOfferDto updateJobOffer(JobOfferDto jobOfferDto);
    void cancelJobOffer(UUID jobOfferId);
}

