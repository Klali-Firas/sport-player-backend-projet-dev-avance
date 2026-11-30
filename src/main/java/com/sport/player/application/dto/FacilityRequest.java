package com.sport.player.application.dto;

import jakarta.validation.constraints.*;
import java.time.LocalDate;
import com.sport.player.domain.model.FacilityStatus;

public record FacilityRequest(
        @NotBlank @Size(max = 150) String name,
        @NotBlank @Size(max = 100) String type,
        @NotBlank @Size(max = 255) String address,
        @NotNull FacilityStatus status,
        @NotNull @PositiveOrZero Integer capacity
) {}
