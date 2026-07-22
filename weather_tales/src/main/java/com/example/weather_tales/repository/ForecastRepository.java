package com.example.weather_tales.repository;

import com.example.weather_tales.model.Forecast;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;


@Repository
public interface ForecastRepository extends MongoRepository<Forecast, String> {
    List<Forecast> findAllByCityIgnoreCase(String city);

    Optional<Forecast> findTopByCityIgnoreCaseOrderByValidAtDesc(String city);
}
