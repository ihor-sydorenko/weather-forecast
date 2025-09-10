package code.challenge.weather.api.controller;

import code.challenge.weather.api.config.ForecastProperties;
import code.challenge.weather.api.dto.WeatherForecastData;
import code.challenge.weather.api.service.WeatherService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RequiredArgsConstructor
@RequestMapping("/forecast")
@RestController
public class WeatherController {
    private final WeatherService weatherService;
    private final ForecastProperties weatherProperties;

    @GetMapping("/tomorrow")
    public WeatherForecastData getForecast() {
        return weatherService.getForecastData(weatherProperties.getCities());
    }
}
