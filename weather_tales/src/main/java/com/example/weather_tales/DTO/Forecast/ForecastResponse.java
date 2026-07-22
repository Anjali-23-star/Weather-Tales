package com.example.weather_tales.DTO.Forecast;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

/**
 * A response for forecast.
 */
@Getter
@Setter
public class ForecastResponse {
    private String id;

    private String city;

    private LocalDateTime validAt;

    private double temperature;

    private double feelsLike;

    private double humidity;

    private double pressure;

    private double windSpeed;

    private Double precipitation;

    private String weatherInsight;

    private String weatherCondition;

    private String weatherExplanation;

    private String weatherSuggestion;

    private String scienceFact;
}

