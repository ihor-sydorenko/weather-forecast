package code.challenge.weather.api.service;

import code.challenge.weather.api.config.TestUtil;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PrintTableServiceImplTest {
    private final PrintTableServiceImpl target = new PrintTableServiceImpl();

    @Test
    void shouldDisplayWeatherDataAndNotFail() {
        assertDoesNotThrow(() -> target.printForecastTable(TestUtil.buildWeatherForecastData()));
    }

}