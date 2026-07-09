package com.moodmusic.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import com.moodmusic.model.ActivityType;


@Schema(
    name = "ActivityRequest",
    description = "Request payload used to record a user's interaction with a track."
)
public class ActivityRequest {

    @Schema(
        description = "Unique identifier of the track the user interacted with.",
        example = "5",
        requiredMode = Schema.RequiredMode.REQUIRED
    )
    private Long trackId;
    
    @Schema(
        description = "Type of activity performed by the user.",
        example = "PLAYED",
        allowableValues = {
            "PLAYED",
            "LIKED",
            "SKIPPED",
            "MOOD_SELECTED"
        },
        requiredMode = Schema.RequiredMode.REQUIRED
    )
    private ActivityType activityType;

    @Schema(
        description = "Optional metadata providing additional context about the activity.",
        example = "Played from recommendations page"
    )
    private String metadata;

    public ActivityRequest() {

    }

    public ActivityRequest(Long trackId, ActivityType activityType, String metadata) {
        this.trackId = trackId;
        this.activityType = activityType;
        this.metadata = metadata;
    }

    public Long getTrackId() {
        return trackId;
    }

    public void setTrackId(Long trackId) {
        this.trackId = trackId;
    }

    public ActivityType getActivityType() {
        return activityType;
    }

    public void setActivityType(ActivityType activityType) {
        this.activityType = activityType;
    }

    public String getMetadata() {
        return metadata;
    }

    public void setMetadata(String metadata) {
        this.metadata = metadata;
    }
    
}
