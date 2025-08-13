package com.consol.org.data.document.sub;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class TransactionBalance {

    private BigDecimal principalBalanceBefore;
    private BigDecimal principalBalanceAfter;
    private BigDecimal commissionBalanceBefore;
    private BigDecimal commissionBalanceAfter;
    private BigDecimal cashBalanceBefore;
    private BigDecimal cashBalanceAfter;

}
