package com.sport.player.application.dto;

import jakarta.validation.constraints.*;
import java.time.LocalDate;
import com.sport.player.domain.model.AchievementLevel;
import com.sport.player.domain.model.RecipientType;

public record AchievementRequest(
        @NotBlank @Size(max = 200) String title,
        @Size(max = 2000) String description,
        @NotNull AchievementLevel level,
        @NotNull LocalDate awardedAt,
        @NotNull RecipientType recipientType,
        @NotNull @Positive Long recipientId
) {}
