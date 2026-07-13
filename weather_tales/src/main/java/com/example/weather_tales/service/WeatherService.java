package com.example.weather_tales.service;

import com.example.weather_tales.DTO.openweather.OpenWeatherResponse;
import com.example.weather_tales.WeatherClient;
import com.example.weather_tales.model.WeatherObservation;
import com.example.weather_tales.repository.WeatherObservationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class WeatherService {

    @Autowired
    private WeatherObservationRepository mongoRepository;

    @Autowired
    private WeatherClient weatherClient;

    /**
     * Gets weather observations.
     *
     * @return Weather observations.
     */
    public List<WeatherObservation> getWeather() {
        final var weatherData = mongoRepository.findAll();

        return weatherData;
    }

    /**
     * Gets a weather detail belonging to the particular 'id' specified.
     * @param id The particular id for which weather observation is to be fetched.
     *
     * @return The weather detail of that particular id.
     */
    public WeatherObservation getWeatherById(final String id) {
        final var weatherDetail = mongoRepository.findById(id).orElse(null);

        return weatherDetail;
    }

    /**
     * Saves a new weather observation.
     *
     * @param weatherObservation The new weather observation to be added.
     *
     * @return Successful message.
     */
    public WeatherObservation saveWeatherObservation(WeatherObservation weatherObservation) {
        final var weather = mongoRepository.save(weatherObservation);

        return weather;
    }

    /**
     * Gets response from 3 party API for current weather for the specified city.
     *
     * @param city The city for which the current weather is to be read.
     *
     * @return
     */
    public OpenWeatherResponse getOpenWeatherResponse(String city) {
       return weatherClient.getCurrentWeather(city);
    }

}
