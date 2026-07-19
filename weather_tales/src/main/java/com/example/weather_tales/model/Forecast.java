package com.example.weather_tales.model;

import lombok.Getter;
import lombok.Setter;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;

/**
 * A weather forecast.
 */
@Getter
@Setter
@Document(collection = "forecast")
public class Forecast {
    @Id
    private String id;

    private String city;

    private LocalDateTime validAt;

    private double temperature;

    private double feelsLike;

    private double humidity;

    private double pressure;

    private double windSpeed;

    private Double precipitation;

    private String weatherCondition;

    // Setting the unix time to system's local time.
    public void setValidAt(final long dt) {
        // Convert second into an instant.
        Instant instant = Instant.ofEpochSecond(dt);

        // Apply system default timezone to get Local Date time.
        LocalDateTime localDateTime = LocalDateTime.ofInstant(instant, ZoneId.systemDefault());

        this.validAt = localDateTime;
    }
}
