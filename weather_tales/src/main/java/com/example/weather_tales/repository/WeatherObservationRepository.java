package com.example.weather_tales.repository;

import com.example.weather_tales.model.WeatherObservation;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface WeatherObservationRepository extends MongoRepository<WeatherObservation, String> {
}
