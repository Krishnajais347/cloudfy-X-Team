package com.cloudfy.model;

import jakarta.persistence.*;

@Entity
@Table(name = "weather_song_map")
public class WeatherSongMap {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@Column(name = "weather_type", nullable = false, unique = true)
	private String weatherType;

	@Column(name = "song_url", nullable = false)
	private String songUrl;

	public WeatherSongMap() {
	}

	public WeatherSongMap(String weatherType, String songUrl) {
		this.weatherType = weatherType;
		this.songUrl = songUrl;
	}

	public Long getId() {
		return id;
	}

	public String getWeatherType() {
		return weatherType;
	}

	public void setWeatherType(String weatherType) {
		this.weatherType = weatherType;
	}

	public String getSongUrl() {
		return songUrl;
	}

	public void setSongUrl(String songUrl) {
		this.songUrl = songUrl;
	}
}