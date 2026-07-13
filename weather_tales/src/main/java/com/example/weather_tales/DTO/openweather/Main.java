package com.example.weather_tales.DTO.openweather;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Main {
    private int temp;

    private int feels_like;

    private int temp_min;

    private int temp_max;

    private int pressure;

    private int humidity;

    private int sea_level;

    private int grnd_level;
}
