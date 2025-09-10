package code.challenge.weather.api.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.google.gson.annotations.SerializedName;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class Day {
    @SerializedName("mintemp_c")
    private double minTemp;
    @SerializedName("maxtemp_c")
    private double maxTemp;
    @SerializedName("avghumidity")
    private double humidity;
    @SerializedName("maxwind_kph")
    private double windSpeed;
}
