package com.example.demostart2;

import java.util.Set;

/**
 * DTO for {@link Vet}
 */
public record VetDto1(Long id, String lastName, Set<SpecialityDto> specialities) {
    /**
     * DTO for {@link Speciality}
     */
    public record SpecialityDto(Long id) {
    }
}