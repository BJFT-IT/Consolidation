package com.consol.org.data.document.sub;

import com.fasterxml.jackson.annotation.JsonAlias;
import lombok.Data;

import java.math.BigDecimal;
import java.util.Map;

@Data
public class RateExchangerResponseDTO {

    private String status;
    private int code;
    private Map<String,  Conversion> response;

    @Data
    public static class Conversion {
        private String sourceCurrency;
        private String destinationCurrency;
        private String sourceCountry;
        private String destinationCountry;
        private BigDecimal sourceAmount;
        private BigDecimal destinationAmount;
        @JsonAlias("rateSourceToDestination")
        private BigDecimal rate;
        @JsonAlias("ajustmentRateSourceToDestination")
        private BigDecimal adjustmentRateSourceToDestination;
        private BigDecimal rateMargin;//The difference between the real (live) rate and the configured rate: Used by Currencies Trees
    }

    public boolean isNok() {
        return this.response == null || this.response.isEmpty();
    }

    public Conversion conversionTo(String from, String to) {
        return this.response.get((from + to).toUpperCase());
    }

    public void merge(Map<String,  Conversion> conversionMap) {
        if(this.response == null) {
            this.response = conversionMap;
        } else if(conversionMap != null) {
            for (Map.Entry<String, Conversion> entry : conversionMap.entrySet()) {
                if(! this.response.containsKey(entry.getKey())) {
                    this.response.put(entry.getKey(), entry.getValue());
                }
            }
        }
    }

}
