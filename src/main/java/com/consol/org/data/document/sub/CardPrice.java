package com.consol.org.data.document.sub;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class CardPrice {

    private BigDecimal price;
    private BigDecimal maxRechargePerTrx;
    private BigDecimal monthlyRechargeLimit;
    private BigDecimal maxBalanceOnCard;
    private String     currency;

}
