package com.sport.player.domain.model;

public class Team {
    private Long id;
    private String name;
    private Long sportCategoryId;

    public Team() {}

    public Team(Long id, String name, Long sportCategoryId) {
        this.id = id;
        this.name = name;
        this.sportCategoryId = sportCategoryId;
    }

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public Long getSportCategoryId() { return sportCategoryId; }
    public void setSportCategoryId(Long sportCategoryId) { this.sportCategoryId = sportCategoryId; }
}