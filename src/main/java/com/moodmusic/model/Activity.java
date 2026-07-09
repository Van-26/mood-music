package com.moodmusic.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "user_activity")
public class Activity {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Who performed the action
    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    // Optional: some activities may not involve a track (e.g., mood selection)
    @ManyToOne
    @JoinColumn(name = "track_id")
    private Track track;

    // Type of activity (PLAY, LIKE, MOOD_SELECT, etc)
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private ActivityType activityType;

    // When the event happened
    @Column(nullable = false)
    private LocalDateTime timestamp;

    // Optional flexible field for future use (device info, session data, etc.)
    @Column(columnDefinition = "TEXT")
    private String metadata;

    public Activity() {}

    public Activity(User user, Track track, ActivityType activityType, LocalDateTime timestamp) {
        this.user = user;
        this.track = track;
        this.activityType = activityType;
        this.timestamp = timestamp;
    }

    public Long getId() {
        return id;
    }

    public User getUser() {
        return user;
    }

    public Track getTrack() {
        return track;
    }

    public ActivityType getActivityType() {
        return activityType;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public String getMetadata() {
        return metadata;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public void setTrack(Track track) {
        this.track = track;
    }

    public void setActivityType(ActivityType activityType) {
        this.activityType = activityType;
    }

    public void setTimestamp(LocalDateTime timestamp) {
        this.timestamp = timestamp;
    }

    public void setMetadata(String metadata) {
        this.metadata = metadata;
    }
}
