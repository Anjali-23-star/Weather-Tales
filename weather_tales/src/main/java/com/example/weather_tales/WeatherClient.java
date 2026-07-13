package com.example.weather_tales;

import com.example.weather_tales.DTO.openweather.OpenWeatherResponse;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

// Connecting with external Open Weather API.
@Component
public class WeatherClient {
    private String API_KEY;

    @Value("${OPEN_WEATHER_API_KEY}")
    public void setAPI_KEY(String API_KEY) {
        this.API_KEY = API_KEY;
    }

    public OpenWeatherResponse getCurrentWeather(String city) {
        OpenWeatherResponse openWeatherResponse = null;

        RestClient restClient = RestClient.builder().build();

        String response = restClient.get()
                .uri("http://api.openweathermap.org/data/2.5/weather?q=city&units=metric&lang=en&appid="+API_KEY)
                .retrieve()
                .body(String.class);

        // Converting response into our DTO.
        try{
            ObjectMapper objectMapper = new ObjectMapper();

            openWeatherResponse = objectMapper.readValue(response, OpenWeatherResponse.class);
        }catch(Exception e) {
            e.printStackTrace();
        }

        return openWeatherResponse;
    }
}