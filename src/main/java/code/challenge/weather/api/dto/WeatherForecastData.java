package code.challenge.weather.api.dto;

import java.util.LinkedHashMap;
import java.util.Map;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class WeatherForecastData {
    private Map<String, Map<String, WeatherData>> forecastData = new LinkedHashMap<>();
}
