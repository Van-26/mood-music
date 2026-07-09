package com.moodmusic.dto;

import jakarta.validation.constraints.NotBlank;


public class MoodRequest {
    @NotBlank(message = "Mood name is required")
        private String name;

        private String description;

        // GETTERS
        public String getName() {
            return name;
        }

        public String getDescription() {
            return description;
        }

        // SETTERS
        public void setName(String name) {
            this.name = name;
        }

        public void setDescription(String description) {
            this.description = description;
        }
}
