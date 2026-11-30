package com.sport.player.application.dto;

import jakarta.validation.constraints.*;
import java.time.LocalDate;
import com.sport.player.domain.model.EquipmentStatus;

public record EquipmentRequest(
        @NotBlank @Size(max = 150) String name,
        @NotBlank @Size(max = 100) String category,
        @NotNull @PositiveOrZero Integer quantity,
        @NotNull EquipmentStatus status,
        @Size(max = 255) String location,
        Long facilityId
) {}
