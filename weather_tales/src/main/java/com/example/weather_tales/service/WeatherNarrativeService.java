package com.example.weather_tales.service;

import com.example.weather_tales.DTO.Forecast.WeatherNarrative;
import com.example.weather_tales.model.Forecast;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

// Explanation for the current weather and suggested actions.
@Service
public class WeatherNarrativeService {
    @Autowired
    WeatherNarrative weatherNarrative;

    WeatherNarrative createNarrative(Forecast forecast) {
        if(forecast.getHumidity()>80) {
            weatherNarrative.setInsight("Today's weather will feel more humid and uncomfortable than the temperature alone suggests.");
            weatherNarrative.setExplanation("Humidity is the amount of water vapor in the air. When humidity is high, sweat evaporates more slowly, making it harder for your body to cool itself.");
            weatherNarrative.setRecommendation( "Stay hydrated, wear light clothing, and reduce strenuous outdoor activity during the hottest hours.");
        }
        else if(forecast.getFeelsLike()> forecast.getTemperature()+2) {
            weatherNarrative.setInsight("The weather will feel warmer than the actual air temperature.");
            weatherNarrative.setExplanation("The 'feels like' temperature combines air temperature with factors such as humidity and wind. Today, those conditions make the environment feel hotter than the thermometer reading.");
            weatherNarrative.setRecommendation("Take regular breaks in the shade and drink water frequently if you're spending time outdoors.");
        }
        else if(forecast.getWindSpeed()>8) {
            weatherNarrative.setInsight("Strong winds will noticeably influence outdoor comfort today.");
            weatherNarrative.setExplanation("Moving air carries away the thin layer of warm air surrounding your body, increasing heat loss and making the weather feel cooler.");
            weatherNarrative.setRecommendation("Secure loose outdoor items and consider wearing an extra layer if you'll be outside for long periods.");
        }
        else if(forecast.getWeatherCondition().equalsIgnoreCase("Rain")) {
            weatherNarrative.setInsight("Rain is expected to be the dominant weather condition today.");
            weatherNarrative.setExplanation("Rain forms when moist air cools and water vapor condenses into droplets that become heavy enough to fall to the ground.");
            weatherNarrative.setRecommendation("Carry an umbrella, allow extra travel time, and be cautious on wet roads and walkways.");
        }
        else if(forecast.getWeatherCondition().equalsIgnoreCase("Clouds")) {
            weatherNarrative.setInsight("Cloud cover will dominate today's sky.");
            weatherNarrative.setExplanation("Clouds reduce the amount of sunlight reaching the ground, which can moderate daytime heating and influence local temperatures.");
            weatherNarrative.setRecommendation("Expect limited sunshine and check for changing conditions if you have outdoor plans.");
        }
        else{
            weatherNarrative.setInsight("Today's weather is generally stable.");
            weatherNarrative.setExplanation("Current weather conditions do not indicate any dominant atmospheric factor that would significantly affect comfort or safety.");
            weatherNarrative.setRecommendation("Enjoy your day while staying aware of any updates to the local forecast.");
        }

        return weatherNarrative;
    }
}