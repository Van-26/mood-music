package com.moodmusic.repository;

import com.moodmusic.model.Activity;
import com.moodmusic.model.ActivityType;
import com.moodmusic.model.Track;
import com.moodmusic.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

@Repository
public interface ActivityRepository extends JpaRepository<Activity, Long> {

    // Fetch all activities for a specific user
    List<Activity> findByUser(User user);

    // Track Activity Queries
    List<Activity> findByTrack(Track track);

    // Analytics / Recommendation Queries
    long countByTrackAndActivityType(
        Track track,
        ActivityType activityType
    );

    @Query
    ("""
        SELECT a.track.id, a.activityType, COUNT(a)
        FROM Activity a
        WHERE a.track IS NOT NULL
        GROUP BY a.track.id, a.activityType        
    """)
    List<Object[]> getActivityCountGroupedByTrack();
}
