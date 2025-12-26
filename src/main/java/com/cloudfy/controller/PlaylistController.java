package com.cloudfy.controller;



import com.cloudfy.service.MusicService;
import com.cloudfy.service.WeatherService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/api")
public class PlaylistController {

    @Autowired
    private WeatherService weatherService;

    @Autowired
    private MusicService musicService;

    // GET /api/playlist?city=Delhi
    @GetMapping("/playlist")
    public Map<String, Object> getPlaylist(@RequestParam(defaultValue = "Delhi") String city) {
        String weather = weatherService.getCurrentWeather(city);
        List<String> songs = musicService.getPlaylistForMood(weather);
        Map<String,Object> res = new HashMap<>();
        res.put("weather", weather);
        res.put("songs", songs);
        return res;
    }
}