package com.example.weather_tales.jobs;

import com.example.weather_tales.service.ForecastService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.scheduling.annotation.Scheduled;

import java.util.List;

// Refresh forecast every hour.
@EnableScheduling
public class ForecastRefreshScheduler {

    @Autowired
    private ForecastService forecastService;

    @Scheduled(cron = "0 0 * 0 0 0")
    @Value("${weather.tracked-cities}")
    public void scheduleForecastRefresh(List<String> cities) {
        for (final var city : cities) {
            forecastService.refreshForecast(city);
        }
    }
}
