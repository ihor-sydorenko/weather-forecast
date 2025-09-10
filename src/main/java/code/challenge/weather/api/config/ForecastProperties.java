package code.challenge.weather.api.config;

import java.util.Set;

import lombok.Getter;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;

@Getter
@Configuration
public class ForecastProperties {
    @Value("${forecast.cities}")
    private Set<String> cities;
}
