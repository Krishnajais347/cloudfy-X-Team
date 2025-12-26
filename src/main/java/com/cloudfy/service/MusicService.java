package com.cloudfy.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.*;

@Service
public class MusicService {

	@Value("${music.api.base:http://localhost:4000}") // set in application.properties
	private String musicApiBase;

	private final RestTemplate rest = new RestTemplate();

	// mood: "rain", "clouds", "clear"
	@SuppressWarnings("unchecked")
	public List<String> getPlaylistForMood(String mood) {
		try {
			// Example external API expected: GET {musicApiBase}/music/{mood}
			String url = musicApiBase + "/music/" + mood;
			Map resp = rest.getForObject(url, Map.class);
			if (resp != null && resp.containsKey("songs")) {
				Object songsObj = resp.get("songs");
				if (songsObj instanceof List) {
					List<String> list = (List<String>) songsObj;
					if (!list.isEmpty())
						return list;
				}
			}
		} catch (Exception ex) {
			System.out.println("Music API error: " + ex.getMessage());
		}

		// fallback local simple playlist (relative paths to static folder)
		List<String> fallback = new ArrayList<>();
		if ("rain".equals(mood)) {
			fallback.add("/music/rainy.mp3");
			fallback.add("/music/rainy2.mp3");
			fallback.add("/music/rainy3.mp3");
		} else if ("clouds".equals(mood)) {
			fallback.add("/music/cloudy.mp3");
			fallback.add("/music/cloudy2.mp3");
		} else {
			fallback.add("/music/sunny.mp3");
			fallback.add("/music/sunny2.mp3");
		}
		return fallback;
	}
}