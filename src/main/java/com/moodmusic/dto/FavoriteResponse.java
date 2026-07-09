package com.moodmusic.dto;

public class FavoriteResponse {
    
    private Long favoriteId;
    private Long trackId;
    private String trackTitle;
    private String genre;
    private Integer energyLevel;

    public FavoriteResponse(
            Long favoriteId,
            Long trackId,
            String trackTitle,
            String genre,
            Integer energyLevel) {

        this.favoriteId = favoriteId;
        this.trackId = trackId;
        this.trackTitle = trackTitle;
        this.genre = genre;
        this.energyLevel = energyLevel;
    }

    public Long getFavoriteId() {
        return favoriteId;
    }

    public Long getTrackId() {
        return trackId;
    }

    public String getTrackTitle() {
        return trackTitle;
    }

    public String getGenre() {
        return genre;
    }

    public Integer getEnergyLevel() {
        return energyLevel;
    }
}
