package code.challenge.weather.api.config;

import code.challenge.weather.api.client.RetrofitApiClient;
import lombok.RequiredArgsConstructor;
import okhttp3.OkHttpClient;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

@Configuration
@RequiredArgsConstructor
public class RetrofitClientConfiguration {
    private final ClientProperties clientProperties;

    @Bean
    public RetrofitApiClient retrofitApiClient() {
        OkHttpClient.Builder httpClient = new OkHttpClient.Builder();

        Retrofit retrofit = new Retrofit.Builder()
                .baseUrl(clientProperties.getBaseUrl())
                .addConverterFactory(GsonConverterFactory.create())
                .client(httpClient.build())
                .build();
        return retrofit.create(RetrofitApiClient.class);
    }
}
