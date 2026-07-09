package com.moodmusic.dto;

public class MoodResponse {
    private Long id;
    private String name;
    private String description;

    public MoodResponse(Long id, String name, String description) {
        this.id = id;
        this.name = name;
        this.description = description;
    }

    // GETTERS
    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }
}
