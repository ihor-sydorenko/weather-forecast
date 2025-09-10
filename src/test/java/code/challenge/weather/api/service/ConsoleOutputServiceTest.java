package code.challenge.weather.api.service;

import code.challenge.weather.api.config.TestUtil;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ConsoleOutputServiceTest {
    private final ConsoleOutputService target = new ConsoleOutputService();

    @Test
    void shouldDisplayWeatherDataAndNotFail() {
        assertDoesNotThrow(() -> target.printForecastTable(TestUtil.buildWeatherForecastData()));
    }
}