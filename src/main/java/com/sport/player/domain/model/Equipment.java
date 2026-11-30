package com.sport.player.domain.model;

import java.time.LocalDate;

public record Equipment(Long id, String name, String category, Integer quantity, EquipmentStatus status, String location, Long facilityId) {}
