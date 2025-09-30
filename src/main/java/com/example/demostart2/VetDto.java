package com.example.demostart2;

import java.util.Set;

/**
 * DTO for {@link Vet}
 */
public record VetDto(Long id, String lastName, Set<Long> specialityIds) {
}