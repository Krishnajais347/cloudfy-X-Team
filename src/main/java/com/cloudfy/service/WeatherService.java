package com.cloudfy.service;



import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.List;
import java.util.Map;


@Service
public class WeatherService {

    RestTemplate rest = new RestTemplate();

    public String getCurrentWeather(String city) {
        try {
            // 1. Get Lat/Lon
            String geoUrl = "https://geocoding-api.open-meteo.com/v1/search?name=" + city;
            Map geoRes = rest.getForObject(geoUrl, Map.class);

            List<Map> results = (List<Map>) geoRes.get("results");
            if (results == null || results.isEmpty()) return "clear";

            double lat = (double) results.get(0).get("latitude");
            double lon = (double) results.get(0).get("longitude");

            // 2. Get weather using lat/lon
            String weatherUrl = "https://api.open-meteo.com/v1/forecast?latitude="
                    + lat + "&longitude=" + lon + "&current_weather=true";

            Map weatherRes = rest.getForObject(weatherUrl, Map.class);
            Map curr = (Map) weatherRes.get("current_weather");

            int code = (int) curr.get("weathercode");

            // 3. Convert code → weather type
            if (code == 0) return "clear";
            if (code == 1 || code == 2 || code == 3) return "clouds";

            if (code >= 51 && code <= 82) return "rain";

            return "clear";

        } catch (Exception e) {
            return "clear";
        }
    }
}