package com.sport.player.application.dto;

public record DashboardOverviewResponse(
        long players,
        long teams,
        long staff,
        long equipment,
        long facilities,
        long achievements,
        long regulations
) {}
