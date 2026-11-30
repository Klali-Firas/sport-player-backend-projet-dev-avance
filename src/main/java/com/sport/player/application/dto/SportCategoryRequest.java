package com.sport.player.application.dto;

import jakarta.validation.constraints.*;
import java.time.LocalDate;

public record SportCategoryRequest(
        @NotBlank @Size(max = 100) String name,
        @Size(max = 100) String subCategory
) {}
