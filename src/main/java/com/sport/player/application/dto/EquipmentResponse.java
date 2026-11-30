package com.sport.player.application.dto;

import com.sport.player.domain.model.EquipmentStatus;

public record EquipmentResponse(Long id, String name, String category, Integer quantity, EquipmentStatus status, String location, Long facilityId) {}
