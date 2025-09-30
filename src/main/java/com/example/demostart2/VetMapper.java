package com.example.demostart2;

import org.mapstruct.*;

@Mapper(unmappedTargetPolicy = ReportingPolicy.IGNORE, componentModel = MappingConstants.ComponentModel.SPRING)
public interface VetMapper {
    Vet toEntity(VetDto vetDto);

    VetDto toVetDto(Vet vet);

    Vet toEntity(VetCreateDto vetCreateDto);

    VetCreateDto toVetCreateDto(Vet vet);

    VetCreatedDto toVetCreatedDto(Vet vet);

    Vet toEntity(VetCreatedDto vetCreatedDto);

    VetDto1 toVetDto1(Vet vet);

    @AfterMapping
    default void linkSpecialities(@MappingTarget Vet vet) {
        vet.getSpecialities().forEach(speciality -> speciality.setVet(vet));
    }
}