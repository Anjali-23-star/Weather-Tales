package com.example.weather_tales.model;

import lombok.Getter;
import lombok.Setter;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Getter
@Setter
@Document(collection="weather_observation")
public class WeatherObservation {
    @Id
    private String id;

    private String city;

    private String country;

    private String observationTime;

    private String temperature;

    private String humidity;

    private String pressure;

    private String windSpeed;

    private String weatherCondition;

    private String createdAt;
}
