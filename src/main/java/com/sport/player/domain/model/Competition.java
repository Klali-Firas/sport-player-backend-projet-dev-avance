package com.sport.player.domain.model;

import java.time.LocalDate;

public class Competition {
    private Long id;
    private String name;
    private LocalDate startDate;
    private LocalDate endDate;
    private CompetitionType type;

    public Competition() {}

    public Competition(Long id, String name, LocalDate startDate, LocalDate endDate, CompetitionType type) {
        this.id = id;
        this.name = name;
        this.startDate = startDate;
        this.endDate = endDate;
        this.type = type;
    }

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public LocalDate getStartDate() { return startDate; }
    public void setStartDate(LocalDate startDate) { this.startDate = startDate; }
    public LocalDate getEndDate() { return endDate; }
    public void setEndDate(LocalDate endDate) { this.endDate = endDate; }
    public CompetitionType getType() { return type; }
    public void setType(CompetitionType type) { this.type = type; }
}