package code.challenge.weather.api.service;

import java.io.IOException;

import code.challenge.weather.api.client.RetrofitApiClient;
import code.challenge.weather.api.config.ClientProperties;
import code.challenge.weather.api.dto.WeatherResponse;
import code.challenge.weather.api.exception.ExternalApiException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClientResponseException;


@Service
@RequiredArgsConstructor
public class RetrofitClientService {
    private static final int DAYS = 2;

    private final RetrofitApiClient retrofitApiClient;
    private final ClientProperties clientProperties;

    public WeatherResponse getForecastByCity(String city) {
        try {
            return retrofitApiClient.getForecast(clientProperties.getApiKey(), city, DAYS)
                    .execute()
                    .body();
        } catch (RestClientResponseException e) {
            throw new ExternalApiException("Can't fetch data from WeatherApi.com", e);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
