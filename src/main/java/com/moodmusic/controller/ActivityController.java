package com.moodmusic.controller;

import com.moodmusic.model.Activity;
import com.moodmusic.model.ActivityType;
import com.moodmusic.service.ActivityService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/activity")
@Tag(
    name = "Activity",
    description = "Endpoints for tracking user interactions with tracks and moods."
)
public class ActivityController {
    
    private final ActivityService activityService;

    public ActivityController(ActivityService activityService) {
        this.activityService = activityService;
    }

    // Log Track-based Activity
    @Operation(
        summary = "Log track activity",
        description = "Records a user's interaction with a specific track, such as playing, liking, or skipping it."
    )
    @ApiResponse(responseCode = "200", description = "Track activity recorded successfully")
    @ApiResponse(responseCode = "400", description = "Invalid request")
    @PostMapping("/track")
    public Activity logTrackActivity(
        @RequestParam Long userId,
        @RequestParam Long trackId,
        @RequestParam ActivityType type
    ) {
        return activityService.logTrackActivity(userId, trackId, type);
    }

    // Log Mood-Based Activity
    @Operation(
        summary = "Log mood activity",
        description = "Records when a user selects a mood. This information can be used to improve future recommendations."
    )
    @ApiResponse(responseCode = "200", description = "Mood activity recorded successfully")
    @ApiResponse(responseCode = "400", description = "Invalid request")
    @PostMapping("/mood")
    public Activity logMoodActivity(
        @RequestParam Long userId,
        @RequestParam ActivityType type
    ) {
        return activityService.logMoodActivity(userId, type);
    }

    // Get User Activity History
    @Operation(
        summary = "Get user activity history",
        description = "Returns all recorded activity events for the specified user."
    )
    @ApiResponse(responseCode = "200", description = "Activity history retrieved successfully")
    @ApiResponse(responseCode = "404", description = "User not found")
    @GetMapping("/{userId}")
    public List<Activity> getUserActivity(@PathVariable Long userId) {
        return activityService.getUserActivity(userId);
    }
}
