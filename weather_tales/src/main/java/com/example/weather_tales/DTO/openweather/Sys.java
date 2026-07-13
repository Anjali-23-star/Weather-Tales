package com.example.weather_tales.DTO.openweather;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@JsonIgnoreProperties(ignoreUnknown = true)
public class Sys {
    private String country;

    private long sunrise;

    private long sunset;
}
