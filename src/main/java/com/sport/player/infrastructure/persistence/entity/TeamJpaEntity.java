package com.sport.player.infrastructure.persistence.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "team")
public class TeamJpaEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "name", nullable = false, unique = true)
    private String name;

    @Column(name = "sport_category_id")
    private Long sportCategoryId;

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public Long getSportCategoryId() { return sportCategoryId; }
    public void setSportCategoryId(Long sportCategoryId) { this.sportCategoryId = sportCategoryId; }
}