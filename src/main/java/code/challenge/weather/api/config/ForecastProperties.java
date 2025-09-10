package code.challenge.weather.api.config;

import lombok.Getter;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;

import java.util.Set;

@Getter
@Configuration
public class ForecastProperties {
    @Value("${forecast.cities}")
    private Set<String> cities;
}
