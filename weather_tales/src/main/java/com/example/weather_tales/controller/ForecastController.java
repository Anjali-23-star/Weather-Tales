package com.example.weather_tales.controller;

import com.example.weather_tales.DTO.Forecast.ForecastResponse;
import com.example.weather_tales.model.Forecast;
import com.example.weather_tales.service.ForecastService;
import com.example.weather_tales.service.InsightService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/forecast")
public class ForecastController {
    @Autowired
    private ForecastService forecastService;

    @Autowired
    private InsightService insightService;

    /**
     * Gets weather for a specified city.
     *
     * @param city The city specified.
     *
     * @return The weather data.
     */
    @GetMapping("/observation/{city}")
    public ForecastResponse getForecastResponse(@PathVariable String city) {
        final var response = forecastService.getOpenWeatherResponse(city);

        return response;
    }

    @GetMapping("/history/{city}")
    public List<ForecastResponse> getForecastHistory(@PathVariable String city) {

        final var response = forecastService.getForecastHistory(city);
        return response;
    }
}