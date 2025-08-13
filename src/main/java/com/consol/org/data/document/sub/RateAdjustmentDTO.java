package com.consol.org.data.document.sub;


import com.consol.org.data.define.CurrencyGroup;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
public class RateAdjustmentDTO {

    private BigDecimal rateFromDefaultToSourceCurrency;
    private BigDecimal rateFromSourceToDefaultCurrency;
    private BigDecimal rateFromSourceToDestinationCurrency;
    private BigDecimal rateFromDestinationToSourceCurrency;
    private BigDecimal amountInSourceCurrency;
    private BigDecimal amountInDefaultCurrency;
    private String     sourceCurrencyCode;
    private BigDecimal amountInDestinationCurrency;
    private String     destinationCurrencyCode;
    private String     defaultCurrencyCode;
    private BigDecimal marginInDestinationCurrency;
    private BigDecimal percentage = BigDecimal.ZERO;//proportion used for the subscription with UBA bank card
    private String dateToComputeMonthsRemains;
    private CurrencyGroup appCurrencyGroup;
    private SDDCountryDTO sdd;

    private RateExchangerResponseDTO rateExchangerResponse;

    public void mergeRateExchanger(RateExchangerResponseDTO rateExchanger) {
        if(this.rateExchangerResponse == null) {
            this.rateExchangerResponse = rateExchanger;
        } else if(rateExchanger != null) {
            this.rateExchangerResponse.merge(rateExchanger.getResponse());
        }
    }

    public String getDateToComputeMonthsRemains() {
        return this.dateToComputeMonthsRemains == null ? LocalDateTime.now().toString() : this.dateToComputeMonthsRemains;
    }

}
