package com.example.weather_tales.service;

import com.example.weather_tales.client.WeatherClient;
import com.example.weather_tales.DTO.Forecast.ForecastResponse;
import com.example.weather_tales.mapper.ForecastMapper;
import com.example.weather_tales.model.Forecast;
import com.example.weather_tales.repository.ForecastRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ForecastService {

    @Autowired
    private ForecastRepository forecastRepository;

    @Autowired
    private WeatherClient weatherClient;

    @Autowired
    private ForecastMapper forecastMapper;

    @Autowired
    private InsightService insightService;

    /**
     * Gets response from 3 party API for current weather for the specified city.
     *
     * @param city The city for which the current weather is to be read.
     *
     * @return
     */
    public ForecastResponse getOpenWeatherResponse(String city) {
       final var forecast = forecastMapper.map(weatherClient.getCurrentWeather(city));

       forecastRepository.save(forecast);

       final var result = forecastMapper.map(forecast);

       return result;
    }

    /**
     * Gets forecasts for a city specified.
     *
     * @param city The city.
     *
     * @return The forecast list.
     */
    public List<ForecastResponse> getForecastHistory(String city) {
        final List<ForecastResponse> forecastResponses = new ArrayList<>();


        // Finds all forecasts belonging to the city.
        final var forecasts = forecastRepository.findAllByCityIgnoreCase(city);

        for(final var forecast: forecasts) {

            var response = new ForecastResponse();

            response = forecastMapper.map(forecast);
            response.setWeatherInsight(insightService.getForecastInsight(forecast));

            forecastResponses.add(response);
        }

        return forecastResponses;
    }

}
