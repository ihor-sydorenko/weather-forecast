package code.challenge.weather.api.config;

import lombok.Getter;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;

@Getter
@Configuration
public class ClientProperties {
    @Value("${api.base.url}")
    private String baseUrl;

    @Value("${api.key}")
    private String apiKey;
}
