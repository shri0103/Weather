package com.example.assessment.controller;

import com.example.assessment.model.Weather;
import com.example.assessment.repository.WeatherRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/weather")
public class WeatherController {

    @Autowired
    private WeatherRepository weatherRepository;

    @PostMapping
    public Weather addWeather(@RequestBody Weather weather) {
        return weatherRepository.save(weather);
    }

    @GetMapping
    public List<Weather> getAllWeather() {
        return weatherRepository.findAll();
    }

    @PutMapping("/{id}")
    public Weather updateWeather(@PathVariable Long id, @RequestBody Weather weather) {

        Weather existing = weatherRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Weather not found"));

        existing.setCity(weather.getCity());
        existing.setTemperature(weather.getTemperature());
        existing.setHumidity(weather.getHumidity());
        existing.setWindSpeed(weather.getWindSpeed());

        return weatherRepository.save(existing);
    }

    @DeleteMapping("/{id}")
    public String deleteWeather(@PathVariable Long id) {
        weatherRepository.deleteById(id);
        return "Deleted successfully";
    }
}