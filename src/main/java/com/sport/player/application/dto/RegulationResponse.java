package com.sport.player.application.dto;

import com.sport.player.domain.model.RegulationStatus;
import java.time.LocalDate;

public record RegulationResponse(Long id, String title, String summary, String category, String jurisdiction, LocalDate effectiveDate, LocalDate reviewDate, String documentUrl, RegulationStatus status) {}
