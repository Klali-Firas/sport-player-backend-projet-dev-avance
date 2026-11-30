package com.sport.player.domain.model;

import java.time.LocalDate;

public record Staff(Long id, String firstName, String lastName, String email, String phone, StaffRole role, Long teamId) {}
