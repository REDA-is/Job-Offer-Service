package com.jobstudent.demo.repositories;

import com.jobstudent.demo.entities.CompanyEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface CompanyRepository extends JpaRepository<CompanyEntity, String> {
    boolean existsByName(String name);
}
