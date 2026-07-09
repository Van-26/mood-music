package com.moodmusic.service;

import com.moodmusic.dto.TrackRequest;
import com.moodmusic.dto.TrackResponse;
import com.moodmusic.model.Track;
import com.moodmusic.model.Mood;
import com.moodmusic.repository.TrackRepository;
import com.moodmusic.repository.MoodRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class TrackService {
    private final TrackRepository trackRepository;
    private final MoodRepository moodRepository;

    public TrackService(TrackRepository trackRepository, MoodRepository moodRepository) {
        this.trackRepository = trackRepository;
        this.moodRepository = moodRepository;
    }

    // Get all tracks
    public List<TrackResponse> getAllTracks() {
        return trackRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    // Create Track
    public TrackResponse createTrack(TrackRequest request) {
        Track track = new Track();
        track.setTitle(request.getTitle());
        track.setGenre(request.getGenre());
        track.setEnergyLevel(request.getEnergyLevel());
        Mood mood = moodRepository.findByName(request.getMood())
            .orElseThrow(() -> new RuntimeException("Mood not found"));
        
        track.setMood(mood);

        Track saved = trackRepository.save(track);

        return mapToResponse(saved);
    }

    // Get tracks by mood
    public List<TrackResponse> getTracksByMood(String mood) {
        return trackRepository.findByMood_Name(mood)
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    // Mapper (Entity -> DTO)
    private TrackResponse mapToResponse(Track track) {
        return new TrackResponse(
            track.getId(),
            track.getTitle(),
            track.getMood().getName(),
            track.getGenre(),
            track.getEnergyLevel()
            );
    }
}
