package com.example.assessment.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.assessment.model.Weather;

public interface WeatherRepository extends JpaRepository<Weather, Long> {
}