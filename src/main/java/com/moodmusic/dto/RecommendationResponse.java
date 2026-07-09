package com.moodmusic.dto;

public class RecommendationResponse {
    
    private Long id;
    private String title;
    private String mood;
    private String genre;
    private int energyLevel;
    
    private double recommendationScore;

    private long playCount;
    private long likeCount;
    private long skipCount;

    public RecommendationResponse() {

    }

    public RecommendationResponse(
        Long id,
        String title,
        String mood,
        String genre,
        int energyLevel,
        double recommendationScore,
        long playCount,
        long likeCount,
        long skipCount
    ) {
        this.id = id;
        this.title = title;
        this.mood = mood;
        this.genre = genre;
        this.energyLevel = energyLevel;
        this.recommendationScore = recommendationScore;
        this.playCount = playCount;
        this.likeCount = likeCount;
        this.skipCount = skipCount;
    }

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

    public double getRecommendationScore() {
        return recommendationScore;
    }

    public long getPlayCount() {
        return playCount;
    }

    public long getLikeCount() {
        return likeCount;
    }

    public long getSkipCount() {
        return skipCount;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setMood(String mood) {
        this.mood = mood;
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }

    public void setEnergyLevel(int energyLevel) {
        this.energyLevel = energyLevel;
    }

    public void setRecommendationScore(double recommendationScore) {
        this.recommendationScore = recommendationScore;
    }

    public void setPlayCount(long playCount) {
        this.playCount = playCount;
    }

    public void setLikeCount(long likeCount) {
        this.likeCount = likeCount;
    }

    public void setSkipCount(long skipCount) {
        this.skipCount = skipCount;
    }
}
