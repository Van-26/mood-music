package com.moodmusic.dto;

public class TrackResponse {
    
    private Long id;
    private String title;
    private String mood;
    private String genre;
    private int energyLevel;

    public TrackResponse(Long id, String title, String mood, String genre, int energyLevel) {
        this.id = id;
        this.title = title;
        this.mood = mood;
        this.genre = genre;
        this.energyLevel = energyLevel;
    }

    // Getters Only (Immutable Response)
    public Long getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getMood() {
        return mood;
    }

    public String getGenre() {
        return genre;
    }

    public int getEnergyLevel() {
        return energyLevel;
    }
}
