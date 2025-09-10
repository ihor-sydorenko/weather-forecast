package code.challenge.weather.api.service;

import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.Set;

import code.challenge.weather.api.dto.ForecastDay;
import code.challenge.weather.api.dto.Hour;
import code.challenge.weather.api.dto.WeatherData;
import code.challenge.weather.api.dto.WeatherForecastData;
import code.challenge.weather.api.dto.WeatherResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;


@Service
@RequiredArgsConstructor
public class RetrofitWeatherServiceImpl implements WeatherService {

    private static final String NOT_AVAILABLE = "N/A";
    private static final int TOMORROW_DAY_INDEX = 1;

    private final RetrofitClientService clientService;

    @Override
    public WeatherForecastData getForecastData(Set<String> cities) {
        WeatherForecastData forecastData = new WeatherForecastData();
        for (String city : cities) {
            WeatherResponse forecastByCity = clientService.getForecastByCity(city);
            ForecastDay nextDay = getForecastDay(forecastByCity);
            String windDirection = getWindDirection(nextDay);

            forecastData.getForecastData().computeIfAbsent(city,
                    k -> new LinkedHashMap<>()).put(nextDay.getDate(),
                    new WeatherData(nextDay.getDay(), windDirection));
        }
        return forecastData;
    }

    private static String getWindDirection(ForecastDay nextDay) {
        return nextDay.getHour().stream()
                .max(Comparator.comparingDouble(Hour::getWindSpeed))
                .map(Hour::getWindDirection)
                .orElse(NOT_AVAILABLE);
    }

    private static ForecastDay getForecastDay(WeatherResponse weatherResponse) {
        return weatherResponse
                .getForecast()
                .getForecastday()
                .get(TOMORROW_DAY_INDEX);
    }
}
