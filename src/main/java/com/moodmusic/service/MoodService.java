package com.moodmusic.service;

import com.moodmusic.dto.MoodRequest;
import com.moodmusic.dto.MoodResponse;
import com.moodmusic.model.Mood;
import com.moodmusic.repository.MoodRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class MoodService {
    
    private final MoodRepository moodRepository;

    public MoodService(MoodRepository moodRepository) {
        this.moodRepository = moodRepository;
    }

    public List<MoodResponse> getAllMoods() {
        return moodRepository.findAll()
                .stream()
                .map(m -> new MoodResponse(
                        m.getId(),
                        m.getName(),
                        m.getDescription()
                ))
                .collect(Collectors.toList());
    }

    public MoodResponse createMood(MoodRequest request) {

        // Prevent Duplicates
        moodRepository.findByName(request.getName()) 
                        .ifPresent(m -> {
                            throw new RuntimeException("Mood already exists");
                        });
        
        Mood mood = new Mood();
        mood.setName(request.getName());
        mood.setDescription(request.getDescription());

        Mood saved = moodRepository.save(mood);

        return new MoodResponse(
                saved.getId(),
                saved.getName(),
                saved.getDescription()
        );
    }
}
