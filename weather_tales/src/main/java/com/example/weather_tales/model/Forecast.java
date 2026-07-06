package com.example.weather_tales.model;

import lombok.Getter;
import lombok.Setter;
import org.springframework.data.annotation.Id;

import java.time.LocalDateTime;

/**
 * A weather forecast.
 */
@Getter
@Setter
public class Forecast {
    @Id
    private int id;

    private String city;

    private LocalDateTime validAt;

    private double temperature;

    private double feelsLike;

    private double humidity;

    private double pressure;

    private double windSpeed;

    private double precipitation;

    private String weatherCondition;
}
