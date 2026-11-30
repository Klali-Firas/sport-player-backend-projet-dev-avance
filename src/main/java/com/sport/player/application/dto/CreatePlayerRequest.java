package com.sport.player.application.dto;

import com.sport.player.domain.model.Position;
import java.time.LocalDate;

// Request from Next.js
public record CreatePlayerRequest(
        String firstName,
        String lastName,
        LocalDate dateOfBirth,
        Position position,
        Long teamId
) {}

