package com.moodmusic;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
// import org.springframework.boot.autoconfigure.domain.EntityScan;

@SpringBootApplication
// @EntityScan("com.moodmusic.model")
public class MoodMusicApplication {

	public static void main(String[] args) {
		SpringApplication.run(MoodMusicApplication.class, args);
	}

}
