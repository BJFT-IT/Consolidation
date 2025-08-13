package com.consol.org.data.document.sub;

import com.consol.org.data.define.BjftOperator;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class SimCard {

    private String number;
    private String pinCode;
    private BigDecimal balance;
    private BigDecimal commission;
    private String registrationName;
    private BjftOperator operator = BjftOperator.MTN;

}
