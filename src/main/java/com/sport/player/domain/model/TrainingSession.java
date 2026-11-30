package com.sport.player.domain.model;

import java.time.LocalDateTime;

public class TrainingSession {
    private Long id;
    private Long playerId;
    private TrainingType type;
    private Intensity intensity;
    private int durationMinutes;
    private LocalDateTime scheduledDate;
    private String notes;

    // Constructor, Getters, Setters (Standard)
    public TrainingSession() {}
    public TrainingSession(Long id, Long playerId, TrainingType type, Intensity intensity, int durationMinutes, LocalDateTime scheduledDate, String notes) {
        this.id = id; this.playerId = playerId; this.type = type; this.intensity = intensity;
        this.durationMinutes = durationMinutes; this.scheduledDate = scheduledDate; this.notes = notes;
    }
    // ... (Add standard getters and setters for all fields)
    public Long getId() { return id; } public void setId(Long id) { this.id = id; }
    public Long getPlayerId() { return playerId; } public void setPlayerId(Long playerId) { this.playerId = playerId; }
    public TrainingType getType() { return type; } public void setType(TrainingType type) { this.type = type; }
    public Intensity getIntensity() { return intensity; } public void setIntensity(Intensity intensity) { this.intensity = intensity; }
    public int getDurationMinutes() { return durationMinutes; } public void setDurationMinutes(int durationMinutes) { this.durationMinutes = durationMinutes; }
    public LocalDateTime getScheduledDate() { return scheduledDate; } public void setScheduledDate(LocalDateTime scheduledDate) { this.scheduledDate = scheduledDate; }
    public String getNotes() { return notes; } public void setNotes(String notes) { this.notes = notes; }
}