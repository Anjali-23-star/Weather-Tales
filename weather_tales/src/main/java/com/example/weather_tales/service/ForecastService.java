package com.example.weather_tales.service;

import com.example.weather_tales.client.WeatherClient;
import com.example.weather_tales.DTO.Forecast.ForecastResponse;
import com.example.weather_tales.mapper.ForecastMapper;
import com.example.weather_tales.model.Forecast;
import com.example.weather_tales.repository.ForecastRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class ForecastService {

    @Autowired
    private ForecastRepository forecastRepository;

    @Autowired
    private WeatherClient weatherClient;

    @Autowired
    private ForecastMapper forecastMapper;

    @Autowired
    private WeatherNarrativeService weatherNarrativeService;

    @Autowired
    private WeatherScienceService weatherScienceService;

    /**
     * Gets response from 3 party API for current weather for the specified city.
     *
     * @param city The city for which the current weather is to be read.
     *
     * @return
     */
    public ForecastResponse getCurrentForecast(String city) {
        // fetch the latest forecast.
        Forecast forecast = forecastRepository.findTopByCityIgnoreCaseOrderByValidAtDesc(city).orElse(null);

        // If forecast is not found or is an hour old, we fetch the fresh forecast.
        if(forecast == null || isExpired(forecast)) {
            forecast = forecastMapper.map(weatherClient.getCurrentWeather(city));
        }

        final var narrative = weatherNarrativeService.createNarrative(forecast);
        final var scienceFact = weatherScienceService.scienceFact(forecast);

       ForecastResponse response = forecastMapper.map(forecast);
       response.setWeatherInsight(narrative.getInsight());
       response.setWeatherExplanation(narrative.getExplanation());
       response.setWeatherSuggestion(narrative.getRecommendation());
       response.setScienceFact(scienceFact);

       return response;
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
            var weatherNarrative = weatherNarrativeService.createNarrative(forecast);
            var scienceFact = weatherScienceService.scienceFact(forecast);

            response = forecastMapper.map(forecast);
            response.setWeatherInsight(weatherNarrative.getInsight());
            response.setWeatherExplanation(weatherNarrative.getExplanation());
            response.setWeatherSuggestion(weatherNarrative.getRecommendation());
            response.setScienceFact(scienceFact);

            forecastResponses.add(response);
        }
        return forecastResponses;
    }

    /**
     * Checks if the forecast is an hour old.
     *
     * @param forecast The recent forecast.
     *
     * @return If the forecast is an hour old.
     */
    public boolean isExpired(Forecast forecast) {
        return forecast.getValidAt().isBefore(LocalDateTime.now().minusHours(1));
    }

    // Refresh forecast.
    public void refreshForecast(String city) {
        Forecast forecast = forecastMapper.map(weatherClient.getCurrentWeather(city));
        forecastRepository.save(forecast);
    }
}
