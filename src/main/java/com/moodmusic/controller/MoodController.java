package com.moodmusic.controller;

import com.moodmusic.dto.MoodRequest;
import com.moodmusic.dto.MoodResponse;
import com.moodmusic.service.MoodService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/moods")
@Tag(name = "Mood", description = "Manage moods used by the recommendation engine.")
public class MoodController {
    
    private final MoodService moodService;

    public MoodController(MoodService moodService) {
        this.moodService = moodService;
    }

    @Operation(
        summary = "Get all moods",
        description = "Returns all available moods that users can select for music recommendations."
    )
    @ApiResponse(responseCode = "200", description = "Moods retrived successfully")
    @GetMapping
    public List<MoodResponse> getAllMoods() {
        return moodService.getAllMoods();
    }


    @Operation(
        summary = "Create a new mood",
        description = "Creates a new mood that can be associated with tracks and used by the recommendaiton engine."
    )
    @ApiResponse(responseCode = "200", description = "Mood created successfully")
    @ApiResponse(responseCode = "400", description = "Invalid request")
    @PostMapping public MoodResponse createMood(@Valid @RequestBody MoodRequest request) {
        return moodService.createMood(request);
    }
}