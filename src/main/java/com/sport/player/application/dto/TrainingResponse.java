package com.sport.player.application.dto;

import com.sport.player.domain.model.Intensity;
import com.sport.player.domain.model.TrainingType;

import java.time.LocalDateTime;

public record TrainingResponse(
        Long id,
        Long playerId,
        TrainingType type,
        Intensity intensity,
        int durationMinutes,
        LocalDateTime scheduledDate,
        String notes
) {}
