package com.example.weather_tales.Exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;

// Global Exception handler to handle exceptions.
@RestControllerAdvice
public class GlobalExceptionHandler {

    // Exception for forecast not found.
    @ExceptionHandler(ForecastNotFoundException.class)
    public ResponseEntity<ErrorResponse> handleResourceNotFound(ForecastNotFoundException ex) {
        ErrorResponse error = new ErrorResponse();

        error.setTimestamp(LocalDateTime.now());
        error.setStatus(HttpStatus.NOT_FOUND.value());
        error.setMessage(ex.getMessage());

        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);
    }

    // Exception for 3 party API exception.
    @ExceptionHandler(WeatherProviderException.class)
    public ResponseEntity<ErrorResponse> handleWeatherProviderException(WeatherProviderException ex) {
        ErrorResponse error = new ErrorResponse();

        error.setTimestamp(LocalDateTime.now());
        error.setStatus(HttpStatus.NOT_FOUND.value());
        error.setMessage(ex.getMessage());

        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);
    }
}
