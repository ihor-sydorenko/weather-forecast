package code.challenge.weather.api.service;

import code.challenge.weather.api.dto.WeatherForecastData;

public interface OutputService {
    void printForecastTable(WeatherForecastData forecastData);
}
