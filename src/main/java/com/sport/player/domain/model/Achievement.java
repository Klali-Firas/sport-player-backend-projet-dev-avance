package com.sport.player.domain.model;

import java.time.LocalDate;

public record Achievement(Long id, String title, String description, AchievementLevel level, LocalDate awardedAt, RecipientType recipientType, Long recipientId) {}
