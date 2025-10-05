package com.jobstudent.demo.repositories;

import com.jobstudent.demo.entities.JobOfferEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface JobOfferRepository extends JpaRepository<JobOfferEntity, UUID> {
    Page<JobOfferEntity> findByTitleContainingIgnoreCase(String titlePart, Pageable pageable);
}
