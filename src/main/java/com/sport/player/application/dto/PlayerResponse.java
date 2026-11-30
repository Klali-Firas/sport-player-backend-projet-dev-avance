package com.sport.player.application.dto;

import com.sport.player.domain.model.Position;

import java.time.LocalDate;

// Response to Next.js
public record PlayerResponse(
        Long id,
        String firstName,
        String lastName,
        LocalDate dateOfBirth,
        Position position,
        Long teamId
) {}
