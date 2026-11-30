package com.sport.player.application.dto;

import jakarta.validation.constraints.*;
import java.time.LocalDate;
import com.sport.player.domain.model.RegulationStatus;

public record RegulationRequest(
        @NotBlank @Size(max = 200) String title,
        @NotBlank @Size(max = 2000) String summary,
        @NotBlank @Size(max = 100) String category,
        @NotBlank @Size(max = 150) String jurisdiction,
        @NotNull LocalDate effectiveDate,
        LocalDate reviewDate,
        @Size(max = 2048) String documentUrl,
        @NotNull RegulationStatus status
) {}
