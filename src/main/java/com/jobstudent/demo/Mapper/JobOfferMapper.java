// Mapper/JobOfferMapper.java
package com.jobstudent.demo.Mapper;

import com.jobstudent.demo.DTOS.JobOfferDto;
import com.jobstudent.demo.entities.JobOfferEntity;
import org.mapstruct.*;

import java.util.List;

@Mapper(componentModel = "spring", uses = { CompanyMapper.class })
public interface JobOfferMapper {

    // Entity -> DTO
    JobOfferDto toDto(JobOfferEntity entity);

    List<JobOfferDto> toDtoList(List<JobOfferEntity> entities);

    // DTO -> Entity (CREATE)
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "creationTimestamp", ignore = true)
    @Mapping(target = "owner", ignore = true) // <- on laisse le service poser l'owner validé
    JobOfferEntity toEntityForCreate(JobOfferDto dto);

    // DTO -> Entity (UPDATE)
    @Mapping(target = "owner", ignore = true) // idem
    JobOfferEntity toEntity(JobOfferDto dto);
}
