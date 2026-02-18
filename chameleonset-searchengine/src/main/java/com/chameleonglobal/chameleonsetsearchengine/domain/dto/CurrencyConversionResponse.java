package com.chameleonglobal.chameleonsetsearchengine.domain.dto;

import com.fasterxml.jackson.annotation.JsonAnySetter;
import lombok.Getter;

import java.util.HashMap;
import java.util.Map;

@Getter
public class CurrencyConversionResponse {
    // Getter for the conversion rates
    // Map to store the dynamic currency pair conversion rates
    private Map<String, Double> rates = new HashMap<>();

    // Method to dynamically capture any JSON property
    @JsonAnySetter
    public void handleUnknownProperty(String currencyPair, Double rate) {
        rates.put(currencyPair, rate);
    }

    // Convenience method to get a specific currency pair rate
    public Double getRate(String currencyPair) {
        return rates.get(currencyPair);
    }
}
