// DTOS/JobOfferDto.java  (sans description, avec student)
package com.jobstudent.demo.DTOS;
import java.time.*;
import java.util.UUID;

public record JobOfferDto(
        UUID id,
        String title,
        UUID student,
        CompanyDto owner,
        LocalDate startDate,
        LocalDate endDate,
        LocalTime startDayTime,
        LocalTime endDayTime,
        int expirationDays,
        Instant creationTimestamp
) {}
