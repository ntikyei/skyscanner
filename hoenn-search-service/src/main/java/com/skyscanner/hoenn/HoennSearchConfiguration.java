package com.skyscanner.hoenn;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.dropwizard.core.Configuration;
import jakarta.validation.constraints.NotBlank;

public class HoennSearchConfiguration extends Configuration {

    @NotBlank
    private String hotelsSource = "classpath:hotels.json";

    @NotBlank
    private String rentalCarsSource = "classpath:rental_cars.json";

    @JsonProperty
    public String getHotelsSource() {
        return hotelsSource;
    }

    @JsonProperty
    public void setHotelsSource(String hotelsSource) {
        this.hotelsSource = hotelsSource;
    }

    @JsonProperty
    public String getRentalCarsSource() {
        return rentalCarsSource;
    }

    @JsonProperty
    public void setRentalCarsSource(String rentalCarsSource) {
        this.rentalCarsSource = rentalCarsSource;
    }
}
