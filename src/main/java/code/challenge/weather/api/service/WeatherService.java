package code.challenge.weather.api.service;

import java.util.Set;

import code.challenge.weather.api.dto.WeatherForecastData;

public interface WeatherService {
    WeatherForecastData getForecastData(Set<String> cities);
}
