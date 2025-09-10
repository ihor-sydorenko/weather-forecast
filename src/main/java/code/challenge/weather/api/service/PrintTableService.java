package code.challenge.weather.api.service;

import code.challenge.weather.api.dto.WeatherForecastData;

public interface PrintTableService {
    void printForecastTable(WeatherForecastData forecastData);
}
