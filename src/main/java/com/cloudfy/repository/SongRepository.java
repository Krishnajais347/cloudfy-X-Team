package com.cloudfy.repository;



import com.cloudfy.model.WeatherSongMap;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SongRepository extends JpaRepository<WeatherSongMap, Long> {
    WeatherSongMap findByWeatherType(String weatherType);
}