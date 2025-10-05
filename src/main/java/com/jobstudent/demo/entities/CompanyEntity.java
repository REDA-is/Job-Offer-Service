package com.jobstudent.demo.entities;

import jakarta.persistence.*;
import java.util.UUID;

// CompanyEntity.java
@Entity
@Table(name = "company")
public class CompanyEntity {
    @Id
    @Column(length = 200)
    private String name;              // <- PK
    @Column(length = 255)
    private String address;

    // getters/setters
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }
}
