// services/CompanyService.java
package com.jobstudent.demo.services;

import com.jobstudent.demo.DTOS.CompanyDto;
import java.util.List;

public interface CompanyService {
    CompanyDto create(CompanyDto dto);          // crée une company (name = PK)
    List<CompanyDto> list();                    // liste toutes
    CompanyDto get(String name);                // récupère par name
    CompanyDto updateAddress(String name, String newAddress); // met à jour l'adresse
    void delete(String name);                   // supprime par name
}
