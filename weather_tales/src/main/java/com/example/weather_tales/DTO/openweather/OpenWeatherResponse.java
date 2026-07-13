package com.example.weather_tales.DTO.openweather;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

// Object representing Open Weather API response.
@Getter
@Setter
public class OpenWeatherResponse {

    private Coord coord;

    private List<Weather> weather;

    private String base;

    private Main main;

    private int visibility;

    private Wind wind;

    private Clouds clouds;

    private long dt;

    private Sys sys;

    private int timezone;

    private int id;

    private String name;

    private int cod;
}
