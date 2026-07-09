package com.moodmusic.repository;

import com.moodmusic.model.Favorite;
import com.moodmusic.model.User;
import com.moodmusic.model.Track;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface FavoriteRepository extends JpaRepository<Favorite, Long> {

    // Get all favorites for a specific user
    List<Favorite> findByUser(User user);

    // Check if a user already favorited a track
    Optional<Favorite> findByUserAndTrack(User user, Track track);

    // Delete a favorite (useful for "unlike" feature later)
    void deleteByUserAndTrack(User user, Track track);
}
