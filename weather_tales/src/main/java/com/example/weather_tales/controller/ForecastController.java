package com.example.weather_tales.controller;
import com.example.weather_tales.DTO.Forecast.ForecastResponse;
import com.example.weather_tales.service.ForecastService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/forecast")
public class ForecastController {
    @Autowired
    private ForecastService forecastService;


    /**
     * Gets weather for a specified city.
     *
     * @param city The city specified.
     *
     * @return The weather data.
     */
    @GetMapping("/observation/{city}")
    public ForecastResponse getCurrentForecast(@PathVariable String city) {
        final var response = forecastService.getCurrentForecast(city);

        return response;
    }

    @GetMapping("/history/{city}")
    public List<ForecastResponse> getForecastHistory(@PathVariable String city) {

        final var response = forecastService.getForecastHistory(city);
        return response;
    }
}