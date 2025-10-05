// Mapper/CompanyMapper.java
package com.jobstudent.demo.Mapper;

import com.jobstudent.demo.DTOS.CompanyDto;
import com.jobstudent.demo.entities.CompanyEntity;
import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;

@Mapper(componentModel = "spring")
public interface CompanyMapper {

    // Entity -> DTO
    CompanyDto toDto(CompanyEntity entity);

    // DTO -> Entity (mapping complet)
    CompanyEntity toEntity(CompanyDto dto);

    // Mapping "nameOnly" : crée une référence à Company avec seulement le champ name
    @Named("nameOnly")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "name", source = "name")
    CompanyEntity toEntityNameOnly(CompanyDto dto);
}
