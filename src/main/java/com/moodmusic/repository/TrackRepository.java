package com.moodmusic.repository;

import com.moodmusic.model.Track;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TrackRepository extends JpaRepository<Track, Long> {
    List<Track> findByMood_Name(String mood);
}
