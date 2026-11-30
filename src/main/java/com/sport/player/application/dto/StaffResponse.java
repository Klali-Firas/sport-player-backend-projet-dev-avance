package com.sport.player.application.dto;

import com.sport.player.domain.model.StaffRole;

public record StaffResponse(Long id, String firstName, String lastName, String email, String phone, StaffRole role, Long teamId) {}
