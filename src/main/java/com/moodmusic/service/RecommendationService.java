package com.moodmusic.service;

import com.moodmusic.dto.RecommendationResponse;
import com.moodmusic.model.ActivityType;
import com.moodmusic.model.Track;
import com.moodmusic.repository.ActivityRepository;
import com.moodmusic.repository.TrackRepository;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

@Service
public class RecommendationService {
    private final TrackRepository trackRepository;
    private final ActivityRepository activityRepository;

    public RecommendationService(
        TrackRepository trackRepository,
        ActivityRepository activityRepository) {
        this.trackRepository = trackRepository;
        this.activityRepository = activityRepository;
    }

    public List<RecommendationResponse> getRecommendationsByMood(String mood) {
        
        // 1. Fetch Tracks (1 Query)
        List<Track> tracks = trackRepository.findByMood_Name(mood);

        if (tracks.isEmpty()) {
            throw new RuntimeException(
                "Mood not found or no tracks available for mood: " + mood
            );
        }
        
        // 2. Fetch all activity data in one query
        List<Object[]> results =
                activityRepository.getActivityCountGroupedByTrack();

        // 3. Build Lookup map:
        // Map<TrackId, Map<ActivityType, Count>>
        Map<Long, Map<ActivityType, Long>> activityMap = new HashMap<>();

        for (Object[] row: results) {
            Long trackId = (Long) row[0];
            ActivityType type = (ActivityType) row[1];
            Long count = (Long) row[2];

            activityMap
                    .computeIfAbsent(trackId, k -> new HashMap<>())
                    .put(type, count);
        }


        return tracks.stream()
                .map(track -> buildRecommendationResponse(track, activityMap))
                .sorted(
                    Comparator.comparingDouble(
                        RecommendationResponse::getRecommendationScore
                    ).reversed()
                )
                .collect(Collectors.toList());
    }

    private RecommendationResponse buildRecommendationResponse(
                        Track track,
                        Map<Long, Map<ActivityType, Long>> activityMap
    ) {
        Map<ActivityType, Long> stats = activityMap.getOrDefault(track.getId(), new HashMap<>());

        long playCount = stats.getOrDefault(ActivityType.TRACK_PLAYED, 0L);
        long likeCount = stats.getOrDefault(ActivityType.TRACK_LIKED, 0L);
        long skipCount = stats.getOrDefault(ActivityType.TRACK_SKIPPED, 0L);

        double score = track.getEnergyLevel()
                        + (playCount * 2)
                        + (likeCount * 5)
                        - (skipCount * 3);

        return new RecommendationResponse(
            track.getId(),
            track.getTitle(),
            track.getMood().getName(),
            track.getGenre(),
            track.getEnergyLevel(),
            score,
            playCount,
            likeCount,
            skipCount
        );
    }
}
