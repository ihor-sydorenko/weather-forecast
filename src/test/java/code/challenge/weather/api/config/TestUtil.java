package code.challenge.weather.api.config;

import java.util.LinkedHashMap;
import java.util.Map;

import code.challenge.weather.api.dto.Day;
import code.challenge.weather.api.dto.WeatherData;
import code.challenge.weather.api.dto.WeatherForecastData;

public class TestUtil {
    public static final String CITY_1 = "London";
    public static final String CITY_2 = "Paris";
    public static final String NEXT_DATE = "2025-09-10";
    public static final String CURRENT_DAY = "2025-09-09";
    public static final double MAX_TEMP = 10.0;
    public static final double MIN_TEMP = 5.0;
    public static final String NORTH_WIND_DIRECTION = "N";
    public static final String NOT_AVAILABLE = "N/A";

    public static WeatherForecastData buildWeatherForecastData() {
        Map<String, Map<String, WeatherData>> forecastData = new LinkedHashMap<>();
        forecastData.put(CITY_1, Map.of(
                NEXT_DATE, WeatherData.builder()
                        .day(buildDefaultDay())
                        .windDirection(NORTH_WIND_DIRECTION)
                        .build()
        ));

        forecastData.put(CITY_2, Map.of(
                NEXT_DATE, WeatherData.builder()
                        .day(buildDefaultDay())
                        .windDirection(NOT_AVAILABLE)
                        .build()
        ));

        return WeatherForecastData.builder()
                .forecastData(forecastData)
                .build();
    }

    public static Day buildDefaultDay() {
        return Day.builder()
                .maxTemp(MAX_TEMP)
                .minTemp(MIN_TEMP)
                .build();
    }
}
