package com.sport.player.application.dto;

public record CreateTeamRequest(
        String name,
        Long sportCategoryId // Can be null for now
) {}

