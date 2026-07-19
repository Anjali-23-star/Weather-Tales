package com.example.weather_tales.Exception;

public class ForecastNotFoundException extends RuntimeException{

    public ForecastNotFoundException(String message) {
        super(message);
    }
}
