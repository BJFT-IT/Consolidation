package com.consol.org.data.document.sub;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class OmwpMerchantPaymentResponse {

    private int code;
    private String message;
    private String orderNumber;
    private String merchantReference;
    private String paymentDate;
    private BigDecimal amountToPay;
    private BigDecimal fees;
    private BigDecimal totalAmount;
    private String reason;
    private String transactionId;

    @JsonProperty("execution_time")
    private long executionTime;



}
