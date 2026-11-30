package com.sport.player.application.dto;

import jakarta.validation.constraints.*;
import java.time.LocalDate;
import com.sport.player.domain.model.StaffRole;

public record StaffRequest(
        @NotBlank @Size(max = 100) String firstName,
        @NotBlank @Size(max = 100) String lastName,
        @NotBlank @Email @Size(max = 255) String email,
        @Size(max = 50) String phone,
        @NotNull StaffRole role,
        Long teamId
) {}
