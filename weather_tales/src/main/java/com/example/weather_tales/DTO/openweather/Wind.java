package com.example.weather_tales.DTO.openweather;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Wind {
    private int speed;

    private int deg;

    private int gust;
}
