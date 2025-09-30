package com.example.demostart2;

import java.time.LocalDate;

/**
 * DTO for {@link Visit}
 */
public record VisitAppropriateDto(LocalDate date, String description) {
}