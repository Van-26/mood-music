package com.moodmusic.controller;

import com.moodmusic.dto.FavoriteResponse;
import com.moodmusic.service.FavoriteService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/favorites")
@Tag(
    name = "Favorites",
    description = "Manage a user's favorite tracks."
)
public class FavoriteController {
    
    private final FavoriteService favoriteService;

    public FavoriteController(FavoriteService favoriteService) {
        this.favoriteService = favoriteService;
    }

    // POST /favorites
    // Add a track to user's favorites
    @Operation(
        summary = "Add a favorite track",
        description = "Adds a track to the specified user's list of favorite tracks."
    )
    @ApiResponse(responseCode = "200", description = "Track added to favorites")
    @ApiResponse(responseCode = "404", description = "User or track now found")
    @PostMapping
    public FavoriteResponse addFavorite(
            @RequestParam Long userId,
            @RequestParam Long trackId) {
        
        return favoriteService.addFavorite(userId, trackId);
    }

    // GET /favorites/user/{userId}
    // Get all favorites for a user
    @Operation(
        summary = "Get a user's favorite tracks",
        description = "Returns all tracks that have been marked as favorites by the specified user."
    )
    @ApiResponse(responseCode = "200", description = "Favorites retrieved successfully")
    @ApiResponse(responseCode = "404", description = "User not found")
    @GetMapping("/user/{userId}")
    public List<FavoriteResponse> getFavoritesByUser(@PathVariable Long userId) {
        return favoriteService.getFavoritesByUser(userId);
    }

    // DELETE /favorites
    // Remove a favorite
    @Operation(
        summary = "Remove a favorite track",
        description = "Removes a track from the specified user's favorites."
    )
    @ApiResponse(responseCode = "200", description = "Favorite removed successfully")
    @ApiResponse(responseCode = "404", description = "Favorite not found")
    @DeleteMapping
    public void removeFavorite(
            @RequestParam Long userId,
            @RequestParam Long trackId) {
        
        favoriteService.removeFavorite(userId, trackId);
    }
}
