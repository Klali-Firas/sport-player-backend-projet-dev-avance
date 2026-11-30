package com.sport.player.domain.model;

import java.time.LocalDate;

public record Regulation(Long id, String title, String summary, String category, String jurisdiction, LocalDate effectiveDate, LocalDate reviewDate, String documentUrl, RegulationStatus status) {}
