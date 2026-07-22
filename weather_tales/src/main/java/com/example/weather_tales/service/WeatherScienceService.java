package com.example.weather_tales.service;

import com.example.weather_tales.model.Forecast;
import org.springframework.stereotype.Component;

// A service for explaining scientific concepts of weather.
@Component
public class WeatherScienceService {

    public String scienceFact(Forecast forecast) {
        if(forecast.getHumidity()>80) {
            return "Humidity slows the evaporation of sweat, making your body retain more heat. That's why" +
                    "today's feels hotter than the thermometer reading.";
        }
        else if(forecast.getFeelsLike()>forecast.getTemperature()+2) {
            return "Did you know? The 'feels like' temperature isn't measured directly. It's calculated using"+
                    " temperature, humidity and wind because those factors affect how humans actually experience that.";
        }
        else if(forecast.getWindSpeed() >8) {
            return "Wind removes the thin layer of warm air surrounding your skin. This increases heat loss, which is why a windy day often feels cooler than a calm day at the same temperature.";
        }
        else if(forecast.getPressure()<1000) {
            return "Atmospheric pressure is the weight of the air above us. Falling pressure often signals that unstable"+
                    " weather systems are approaching, increasing the likelihood of clouds or rain.";
        }
        else if(forecast.getPressure() >1020) {
            return "High pressure systems are associated with sinking air, which suppresses cloud formation and "+
                    "generally brings calmer, clear weather.";

        }
        else if(forecast.getWeatherCondition().equalsIgnoreCase("rain")) {
            return "Rain forms when moist air rises, cools and condenses into tiny droplets. When those droplets "+
                    "become large enough, gravity pulls them to the ground as rainfall.";
        }
        else if(forecast.getWeatherCondition().equalsIgnoreCase("clouds")) {
            return "Clouds are made of tiny water droplets or ice crystals suspended in the atmosphere. They form when warm, moist air cools to its dew point";
        }
        else if(forecast.getTemperature()>35) {
            return "High temperatures increase the body's cooling demand. Staying hydrated becomes important because your body relies on sweating to regulate its temperature";
        }
        else if(forecast.getTemperature()<5) {
            return "Cold weather causes blood vessels near the skin to narrow, reducing heat loss and helping maintain your body's core temperature.";
        }
        else {
            return "Scientific facts.";
        }
    }
}
