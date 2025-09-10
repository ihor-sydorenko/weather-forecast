package code.challenge.weather.api.service;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.io.IOException;

import code.challenge.weather.api.client.RetrofitApiClient;
import code.challenge.weather.api.config.ClientProperties;
import code.challenge.weather.api.dto.WeatherResponse;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import retrofit2.Call;
import retrofit2.Response;

@ExtendWith(MockitoExtension.class)
class RetrofitClientServiceTest {
    private static final String API_KEY = "api-key";
    private static final String CITY = "London";

    @Mock
    private RetrofitApiClient retrofitApiClient;
    @Mock
    private ClientProperties clientProperties;
    @InjectMocks
    private RetrofitClientService target;

    @Test
    void shouldReturnProperResponseWhenCityProvided() throws IOException {
        var expected = new WeatherResponse();
        Call<WeatherResponse> callMock = mock(Call.class);

        when(callMock.execute()).thenReturn(Response.success(expected));
        when(clientProperties.getApiKey()).thenReturn(API_KEY);
        when(retrofitApiClient.getForecast(anyString(), anyString(), anyInt()))
                .thenReturn(callMock);

        WeatherResponse actual = target.getForecastByCity(CITY);

        assertEquals(expected, actual);
    }
}
