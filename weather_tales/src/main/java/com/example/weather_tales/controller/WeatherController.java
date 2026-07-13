package com.example.weather_tales.controller;

import com.example.weather_tales.DTO.openweather.OpenWeatherResponse;
import com.example.weather_tales.model.WeatherObservation;
import com.example.weather_tales.service.WeatherService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/weather")
public class WeatherController {
    @Autowired
    private WeatherService weatherService;

    @GetMapping()
    public List<WeatherObservation> getWeatherObservation() {

        return weatherService.getWeather();
    }

    @PostMapping()
    public WeatherObservation addWeatherObservation(@RequestBody WeatherObservation weatherObservation) {
        final var success = weatherService.saveWeatherObservation(weatherObservation);

        return success;
    }

    @GetMapping("/{id}")
    public WeatherObservation getWeatherDetail(@PathVariable String id) {
        final var detail = weatherService.getWeatherById(id);

        return detail;
    }

    @GetMapping("/observation/{city}")
    public OpenWeatherResponse getOpenWeatherResponse(@PathVariable String city) {
        final var response = weatherService.getOpenWeatherResponse(city);

        return response;
    }

    @Autowired
    private org.springframework.data.mongodb.core.MongoTemplate mongoTemplate;

    @Autowired
    private MongoRepository mongoRepository;


    @Autowired
    private org.springframework.core.env.Environment env;

    @GetMapping("//")
    public void saveWeatherObservation(WeatherObservation weatherObservation) {

        System.out.println("Database = " + mongoTemplate.getDb().getName());


        System.out.println(env.getProperty("spring.data.mongodb.uri"));
        System.out.println(env.getProperty("spring.data.mongodb.database"));
    }
}
