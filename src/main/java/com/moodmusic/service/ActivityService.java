package com.moodmusic.service;

import com.moodmusic.model.*;
import com.moodmusic.repository.ActivityRepository;
import com.moodmusic.repository.TrackRepository;
import com.moodmusic.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class ActivityService {

    private final ActivityRepository activityRepository;
    private final TrackRepository trackRepository;
    private final UserRepository userRepository;

    public ActivityService(
            ActivityRepository activityRepository,
            TrackRepository trackRepository,
            UserRepository userRepository
    ) {
        this.activityRepository = activityRepository;
        this.trackRepository = trackRepository;
        this.userRepository = userRepository;
    }

    // ============================
    // TRACK ACTIVITY
    // ============================
    public Activity logTrackActivity(Long userId, Long trackId, ActivityType type) {

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found: " + userId));

        Track track = trackRepository.findById(trackId)
                .orElseThrow(() -> new RuntimeException("Track not found: " + trackId));

        return saveActivity(user, track, type, null);
    }

    // ============================
    // MOOD ACTIVITY
    // ============================
    public Activity logMoodActivity(Long userId, ActivityType type) {

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found: " + userId));

        return saveActivity(user, null, type, null);
    }

    // ============================
    // GET USER HISTORY
    // ============================
    public List<Activity> getUserActivity(Long userId) {

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found: " + userId));

        return activityRepository.findByUser(user);
    }

    // ============================
    // CORE SHARED LOGIC
    // ============================
    private Activity saveActivity(
            User user,
            Track track,
            ActivityType type,
            String metadata
    ) {
        Activity activity = new Activity();
        activity.setUser(user);
        activity.setTrack(track);
        activity.setActivityType(type);
        activity.setTimestamp(LocalDateTime.now());
        activity.setMetadata(metadata);

        return activityRepository.save(activity);
    }
}