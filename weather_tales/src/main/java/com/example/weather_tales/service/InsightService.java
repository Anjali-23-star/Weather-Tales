package com.example.weather_tales.service;
import com.example.weather_tales.model.Forecast;
import com.example.weather_tales.repository.ForecastRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * Computes forecast insight for a particular insight.
 */
@Service
public class InsightService {

    @Autowired
    private ForecastRepository forecastRepository;

    public String getForecastInsight(final Forecast forecast) {

        // Effect of humidity.
        if(forecast.getHumidity()>80) {
            return "High humidity can make the air feel heavier and reduce the effectiveness of sweat evaporation.";
        }
        if(forecast.getFeelsLike()>forecast.getTemperature()+2) {
            return "Although the temperature is moderate, it feels warmer because of humidity.";
        }
        if(forecast.getWindSpeed()>8) {
            return "Strong winds can make outdoor conditions feel noticeably cooler.";
        }

        return "Weather looks fine.";
    }
}
