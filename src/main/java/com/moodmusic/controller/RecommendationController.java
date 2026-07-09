package com.moodmusic.controller;

import com.moodmusic.dto.RecommendationResponse;
import com.moodmusic.service.RecommendationService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/recommendations")
@Tag(
        name = "Recommendations",
        description = "Generate ranked music recommendations based on mood and user behavior."
)
public class RecommendationController {

    private final RecommendationService recommendationService;

    public RecommendationController(
            RecommendationService recommendationService) {
        this.recommendationService = recommendationService;
    }


    @Operation(
            summary = "Get recommendations by mood",
            description = """
                    Returns ranked track recommendations based on the selected mood.
                    The recommendation engine considers track metadata and user activity
                    signals to calculate recommendation scores.
                    """
    )
    @ApiResponse(
            responseCode = "200",
            description = "Recommendations generated successfully"
    )
    @ApiResponse(
            responseCode = "404",
            description = "Mood not found"
    )
    @GetMapping("/mood/{mood}")
    public List<RecommendationResponse> getRecommendationsByMood(
            @PathVariable String mood) {

        return recommendationService.getRecommendationsByMood(mood);
    }
}