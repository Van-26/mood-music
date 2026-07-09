package com.moodmusic.service;

import com.moodmusic.model.Favorite;
import com.moodmusic.model.Track;
import com.moodmusic.model.User;
import com.moodmusic.repository.FavoriteRepository;
import com.moodmusic.repository.TrackRepository;
import com.moodmusic.repository.UserRepository;
import org.springframework.stereotype.Service;
import com.moodmusic.dto.FavoriteResponse;

import java.util.List;

@Service
public class FavoriteService {
    
    private final FavoriteRepository favoriteRepository;
    private final UserRepository userRepository;
    private final TrackRepository trackRepository;

    public FavoriteService(
            FavoriteRepository favoriteRepository,
            UserRepository userRepository,
            TrackRepository trackRepository) {
                
        this.favoriteRepository = favoriteRepository;
        this.userRepository = userRepository;
        this.trackRepository = trackRepository;
    }

    // Add a favorite
    public FavoriteResponse addFavorite(Long userId, Long trackId) {
        
        User user = userRepository.findById(userId)
                .orElseThrow(() ->
                    new RuntimeException("User not found"));

        Track track = trackRepository.findById(trackId)
                .orElseThrow(() ->
                    new RuntimeException("Track not found"));

        favoriteRepository.findByUserAndTrack(user, track)
                .ifPresent(f ->
                {
                    throw new RuntimeException("Track already favorited");
                });

        Favorite favorite = new Favorite();
        favorite.setUser(user);
        favorite.setTrack(track);

        Favorite saved = favoriteRepository.save(favorite);

        return mapToResponse(saved);
    }

    // Get all favorites for a user
    public List<FavoriteResponse> getFavoritesByUser(Long userId) {

        User user = userRepository.findById(userId)
                .orElseThrow(() ->
                    new RuntimeException("User not found"));

        return favoriteRepository.findByUser(user)
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    // Remove favorite
    public void removeFavorite(Long userId, Long trackId) {

        User user = userRepository.findById(userId)
                .orElseThrow(() ->
                    new RuntimeException("User not found"));

        Track track = trackRepository.findById(trackId)
                .orElseThrow(() ->
                    new RuntimeException("Track not found"));

        favoriteRepository.deleteByUserAndTrack(user, track);
    }

    private FavoriteResponse mapToResponse(Favorite favorite) {
        return new FavoriteResponse(
            favorite.getId(),
            favorite.getTrack().getId(),
            favorite.getTrack().getTitle(),
            favorite.getTrack().getGenre(),
            favorite.getTrack().getEnergyLevel()
        );
    }
}
