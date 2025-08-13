package com.consol.org.data.document.sub;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class CountryCurrency {

    private String currency;
    private BigDecimal tva;

}
