package code.challenge.weather.api.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.google.gson.annotations.SerializedName;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class Hour {
    private String time;
    @SerializedName("wind_dir")
    private String windDirection;
    @SerializedName("wind_kph")
    private double windSpeed;
}
