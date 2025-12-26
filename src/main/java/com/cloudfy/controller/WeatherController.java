package com.cloudfy.controller;


import com.cloudfy.service.SongService;
import com.cloudfy.service.WeatherService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class WeatherController {

    @Autowired
    private WeatherService weatherService;

    @Autowired
    private SongService songService;

    // Example: GET /api/cloudfy?city=Delhi
    @GetMapping("/cloudfy")
    public Map<String, String> getSongByCity(@RequestParam(defaultValue = "Delhi") String city) {
        String weather = weatherService.getCurrentWeather(city);
        String song = songService.getSongForWeather(weather);

        Map<String, String> res = new HashMap<>();
        res.put("weather", weather);
        res.put("song", song); // relative path like /music/rainy.mp3
        return res;
    }
}