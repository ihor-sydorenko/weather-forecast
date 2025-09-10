package code.challenge.weather.api.service;

import code.challenge.weather.api.dto.WeatherData;
import code.challenge.weather.api.dto.WeatherForecastData;
import org.springframework.stereotype.Service;

@Service
public class PrintTableServiceImpl implements PrintTableService {
    private static final String NOT_AVAILABLE = "N/A";
    private static final String ROW_FORMAT = "| %-11s | %-20s |%n";
    private static final String LINE = "+-------------+----------------------+";

    public void printForecastTable(WeatherForecastData forecastData) {
        String date = forecastData.getForecastData().values().stream()
                .flatMap(m -> m.keySet().stream())
                .findFirst()
                .orElse(NOT_AVAILABLE);

        System.out.println(LINE);
        System.out.printf(ROW_FORMAT, "City", date);
        System.out.println(LINE);

        for (String city : forecastData.getForecastData().keySet()) {
            WeatherData data = forecastData.getForecastData().get(city).get(date);

            System.out.printf(ROW_FORMAT, city,
                    String.format("Min: %.1f°C", data.getDay().getMinTemp()));
            System.out.printf(ROW_FORMAT, "",
                    String.format("Max: %.1f°C", data.getDay().getMaxTemp()));
            System.out.printf(ROW_FORMAT, "",
                    String.format("Hum: %.0f%%", data.getDay().getHumidity()));
            System.out.printf(ROW_FORMAT, "",
                    String.format("Wind: %.1f kph", data.getDay().getWindSpeed()));
            System.out.printf(ROW_FORMAT, "",
                    String.format("Dir: %s", data.getWindDirection()));

            System.out.println(LINE);
        }
    }
}
