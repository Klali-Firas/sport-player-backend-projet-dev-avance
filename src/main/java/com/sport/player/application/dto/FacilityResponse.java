package com.sport.player.application.dto;

import com.sport.player.domain.model.FacilityStatus;

public record FacilityResponse(Long id, String name, String type, String address, FacilityStatus status, Integer capacity) {}
