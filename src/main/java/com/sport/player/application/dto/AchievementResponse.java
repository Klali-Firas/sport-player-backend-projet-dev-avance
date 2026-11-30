package com.sport.player.application.dto;

import com.sport.player.domain.model.AchievementLevel;
import com.sport.player.domain.model.RecipientType;
import java.time.LocalDate;

public record AchievementResponse(Long id, String title, String description, AchievementLevel level, LocalDate awardedAt, RecipientType recipientType, Long recipientId) {}
