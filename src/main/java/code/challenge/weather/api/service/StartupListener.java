package code.challenge.weather.api.service;

import code.challenge.weather.api.config.ForecastProperties;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class StartupListener {
    private final ForecastProperties weatherProperties;
    @Autowired
    private final PrintTableService printTableService;
    @Autowired
    private WeatherService weatherService;

    @EventListener(ApplicationReadyEvent.class)
    public void outputToSTDOUT() {
        printTableService.printForecastTable(
                weatherService.getForecastData(weatherProperties.getCities()));
    }
}
