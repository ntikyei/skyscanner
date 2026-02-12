package com.skyscanner.hoenn.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.NotBlank;

public class Search {
    @NotBlank
    @JsonProperty
    private String city;

    public Search() {
        // Required by Jackson.
    }

    public Search(String city) {
        this.city = city;
    }

    public String getCity() {
        return city;
    }
}
