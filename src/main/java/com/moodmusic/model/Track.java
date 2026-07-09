package com.moodmusic.model;

import jakarta.persistence.*;

@Entity
@Table(name = "tracks")
public class Track {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String title;

    private String genre;

    private Integer energyLevel;

    @ManyToOne
    @JoinColumn(name = "mood_id", nullable = false)
    private Mood mood;

    // Constructors
    public Track() {

    }

    public Track(String title, String genre, Integer energyLevel, Mood mood) {
        this.title = title;
        this.genre = genre;
        this.energyLevel = energyLevel;
        this.mood = mood;
    }

    // Getters
    public Long getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getGenre() {
        return genre;
    }

    public Integer getEnergyLevel() {
        return energyLevel;
    }

    public Mood getMood() {
        return mood;
    }

    // Setters
    public void setTitle(String title) {
        this.title = title;
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }

    public void setEnergyLevel(Integer energyLevel) {
        this.energyLevel = energyLevel;
    }

    public void setMood(Mood mood) {
        this.mood = mood;
    }
}
