package com.sport.player.domain.model;

import java.time.LocalDate;

public record Facility(Long id, String name, String type, String address, FacilityStatus status, Integer capacity) {}
