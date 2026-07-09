package com.moodmusic.controller;

import com.moodmusic.dto.TrackRequest;
import com.moodmusic.dto.TrackResponse;
import jakarta.validation.Valid;
import com.moodmusic.service.TrackService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/tracks")
@Tag(
    name = "Tracks",
    description = "Manage music tracks used by the recommendation engine."
)
public class TrackController {
    
    private final TrackService trackService;

    public TrackController(TrackService trackService) {
        this.trackService = trackService;
    }

    // Get /tracks
    @Operation(
        summary = "Get all tracks",
        description = "Returns all available tracks in the music catalog."
    )
    @ApiResponse(
        responseCode = "200",
        description = "Tracks retrieved successfully"
    )
    @GetMapping
    public List<TrackResponse> getAllTracks() {
        return trackService.getAllTracks();
    }

    // Post /tracks
    @Operation(
        summary = "Create a track",
        description = "Adds a new track t the music catalog with mood, genre, and energy level information."
    )
    @ApiResponse(
        responseCode = "200",
        description = "Track created successfully"
    )
    @ApiResponse(
        responseCode = "400",
        description = "Invalid track data"
    )
    @PostMapping
    public TrackResponse createTrack(@Valid @RequestBody TrackRequest request) {
        return trackService.createTrack(request);
    }

    // GET /tracks/mood/{mood}
    @Operation(
        summary = "Get tracks by mood",
        description = "Tracks retrieved successfully"
    )
    @ApiResponse(
        responseCode = "200",
        description = "Tracks retrieved successfully" 
    )
    @ApiResponse(
        responseCode = "404",
        description = "Mood not found"
    )
    @GetMapping("/mood/{mood}")
    public List<TrackResponse> getTracksByMood(@PathVariable String mood) {
        return trackService.getTracksByMood(mood);
    }
}
