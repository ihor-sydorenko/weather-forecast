package code.challenge.weather.api.service;

import java.util.List;
import java.util.Set;

import code.challenge.weather.api.dto.Forecast;
import code.challenge.weather.api.dto.ForecastDay;
import code.challenge.weather.api.dto.Hour;
import code.challenge.weather.api.dto.WeatherForecastData;
import code.challenge.weather.api.dto.WeatherResponse;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static code.challenge.weather.api.config.TestUtil.CITY_1;
import static code.challenge.weather.api.config.TestUtil.CITY_2;
import static code.challenge.weather.api.config.TestUtil.CURRENT_DAY;
import static code.challenge.weather.api.config.TestUtil.NEXT_DATE;
import static code.challenge.weather.api.config.TestUtil.NORTH_WIND_DIRECTION;
import static code.challenge.weather.api.config.TestUtil.buildDefaultDay;
import static code.challenge.weather.api.config.TestUtil.buildWeatherForecastData;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class RetrofitWeatherServiceTest {
    private static final double DEFAULT_WIND_SPEED = 10.0;

    @Mock
    private RetrofitClientService clientService;
    @InjectMocks
    private RetrofitWeatherService target;

    @Test
    void shouldReturnForecastDataWhenCitiesProvided() {
        var cities = Set.of(CITY_1, CITY_2);
        WeatherForecastData expected = buildWeatherForecastData();

        when(clientService.getForecastByCity(CITY_1)).thenReturn(buildWeatherResponse());
        when(clientService.getForecastByCity(CITY_2)).thenReturn(buildNAWeatherResponse());

        WeatherForecastData actual = target.getForecastData(cities);

        assertNotNull(actual);
        assertEquals(expected, actual);
    }

    private static WeatherResponse buildWeatherResponse() {
        ForecastDay todayForecastDay = ForecastDay.builder()
                .date(CURRENT_DAY)
                .build();
        ForecastDay tomorrowForecastDay = ForecastDay.builder()
                .date(NEXT_DATE)
                .hour(List.of(Hour.builder()
                        .windSpeed(DEFAULT_WIND_SPEED)
                        .windDirection(NORTH_WIND_DIRECTION)
                        .build()))
                .day(buildDefaultDay())
                .build();

        Forecast forecast = Forecast.builder()
                .forecastday(List.of(todayForecastDay,
                        tomorrowForecastDay))
                .build();

        return WeatherResponse.builder()
                .forecast(forecast)
                .build();
    }

    private static WeatherResponse buildNAWeatherResponse() {
        ForecastDay todayForecastDay = ForecastDay.builder()
                .date(CURRENT_DAY)
                .build();
        ForecastDay tomorrowForecastDay = ForecastDay.builder()
                .date(NEXT_DATE)
                .hour(List.of())
                .day(buildDefaultDay())
                .build();

        Forecast forecast = Forecast.builder()
                .forecastday(List.of(todayForecastDay,
                        tomorrowForecastDay))
                .build();

        return WeatherResponse.builder()
                .forecast(forecast)
                .build();
    }
}
