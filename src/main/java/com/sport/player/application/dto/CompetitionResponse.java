package com.sport.player.application.dto;

import com.sport.player.domain.model.CompetitionType;

import java.time.LocalDate;

public record CompetitionResponse(
        Long id,
        String name,
        LocalDate startDate,
        LocalDate endDate,
        CompetitionType type
) {}
