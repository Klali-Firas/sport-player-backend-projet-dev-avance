package com.sport.player.domain.model;

import java.time.LocalDate;

public class Player {
    private Long id;
    private String firstName;
    private String lastName;
    private LocalDate dateOfBirth;
    private Position position;
    private Long teamId; // We store the ID to maintain aggregate boundaries

    // Default constructor for frameworks
    public Player() {}

    public Player(Long id, String firstName, String lastName, LocalDate dateOfBirth, Position position, Long teamId) {
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.dateOfBirth = dateOfBirth;
        this.position = position;
        this.teamId = teamId;
    }

    // Getters and Setters (Standard)
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getFirstName() { return firstName; }
    public void setFirstName(String firstName) { this.firstName = firstName; }
    public String getLastName() { return lastName; }
    public void setLastName(String lastName) { this.lastName = lastName; }
    public LocalDate getDateOfBirth() { return dateOfBirth; }
    public void setDateOfBirth(LocalDate dateOfBirth) { this.dateOfBirth = dateOfBirth; }
    public Position getPosition() { return position; }
    public void setPosition(Position position) { this.position = position; }
    public Long getTeamId() { return teamId; }
    public void setTeamId(Long teamId) { this.teamId = teamId; }
}