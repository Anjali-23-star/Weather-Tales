package com.example.weather_tales.mapper;

import com.example.weather_tales.DTO.Forecast.ForecastResponse;
import com.example.weather_tales.DTO.openweather.OpenWeatherResponse;
import com.example.weather_tales.model.Forecast;
import org.springframework.stereotype.Component;

@Component
public class ForecastMapper {

    public Forecast map(final OpenWeatherResponse source) {
        Forecast target = new Forecast();

        target.setCity(source.getName());
        target.setValidAt(source.getDt());
        target.setTemperature(source.getMain().getTemp());
        target.setFeelsLike(source.getMain().getFeels_like());
        target.setHumidity(source.getMain().getHumidity());
        target.setPressure(source.getMain().getPressure());
        target.setWindSpeed(source.getWind().getSpeed());
        target.setWeatherCondition(source.getWeather().get(0).getMain());

        return target;
    }

    public ForecastResponse map(final Forecast forecast) {
        ForecastResponse target = new ForecastResponse();

        target.setId(forecast.getId());
        target.setCity(forecast.getCity());
        target.setValidAt(forecast.getValidAt());
        target.setTemperature(forecast.getTemperature());
        target.setFeelsLike(forecast.getFeelsLike());
        target.setHumidity(forecast.getHumidity());
        target.setPressure(forecast.getPressure());
        target.setWindSpeed(forecast.getWindSpeed());
        target.setPrecipitation(forecast.getPrecipitation());
        target.setWeatherCondition(forecast.getWeatherCondition());

        return target;
    }
}
