
package com.cloudfy.service;

import com.cloudfy.model.WeatherSongMap;
import com.cloudfy.repository.SongRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class SongService {

	@Autowired
	private SongRepository repo;

	public String getSongForWeather(String weather) {

		if (weather.equals("rain"))
			return "/music/rainy.mp3";
		if (weather.equals("clouds"))
			return "/music/cloudy.mp3";
		return "/music/sunny.mp3";
	}
}