package com.jobstudent.demo.entities;

import jakarta.persistence.*;

import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.UUID;

@Entity
public class JobOfferEntity {
    @Id @GeneratedValue(strategy = GenerationType.AUTO)
    private UUID id;
    private String title;

    private LocalDate startDate;

    private LocalDate endDate;

    private LocalTime startDayTime;

    private LocalTime endDayTime;

    private UUID student;

    private int expirationDays;

    private Instant creationTimestamp;
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "company_name", referencedColumnName = "name", nullable = false)
    private CompanyEntity owner;

    @PrePersist
    void prePersist() {
        if (creationTimestamp == null) creationTimestamp = Instant.now();
    }

    public JobOfferEntity() {}

    public JobOfferEntity(String title, LocalDate startDate, LocalDate endDate,
                          LocalTime startDayTime, LocalTime endDayTime,
                          UUID student, int expirationDays, Instant creationTimestamp) {
        this.title = title;
        this.startDate = startDate;
        this.endDate = endDate;
        this.startDayTime = startDayTime;
        this.endDayTime = endDayTime;
        this.student = student;
        this.expirationDays = expirationDays;
        this.creationTimestamp = creationTimestamp;

    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public void setStartDate(LocalDate startDate) {
        this.startDate = startDate;
    }

    public LocalDate getEndDate() {
        return endDate;
    }

    public void setEndDate(LocalDate endDate) {
        this.endDate = endDate;
    }

    public LocalTime getStartDayTime() {
        return startDayTime;
    }

    public void setStartDayTime(LocalTime startDayTime) {
        this.startDayTime = startDayTime;
    }

    public LocalTime getEndDayTime() {
        return endDayTime;
    }

    public void setEndDayTime(LocalTime endDayTime) {
        this.endDayTime = endDayTime;
    }

    public UUID getStudent() {
        return student;
    }

    public void setStudent(UUID student) {
        this.student = student;
    }

    public int getExpirationDays() {
        return expirationDays;
    }

    public void setExpirationDays(int expirationDays) {
        this.expirationDays = expirationDays;
    }

    public Instant getCreationTimestamp() {
        return creationTimestamp;
    }

    public void setCreationTimestamp(Instant creationTimestamp) {
        this.creationTimestamp = creationTimestamp;
    }
    public void setOwner(CompanyEntity owner) { this.owner = owner; }
    public CompanyEntity getOwner() {
        return owner;
    }
}

