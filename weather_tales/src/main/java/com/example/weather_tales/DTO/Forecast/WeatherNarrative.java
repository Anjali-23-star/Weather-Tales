package com.example.weather_tales.DTO.Forecast;

import lombok.Getter;
import lombok.Setter;
import org.springframework.stereotype.Component;

// Narrates the weather phenomena with insights, explanations and suggestions.
@Getter
@Setter
@Component
public class WeatherNarrative {
    private String insight;

    private String explanation;

    private String recommendation;
}
