package com.consol.org.data.dto;

import lombok.Data;
import net.minidev.json.annotate.JsonIgnore;

import java.math.BigDecimal;

@Data
public class InjectAmountRequest {
    private String transactionNoBefore; //139735788513719360
    private BigDecimal amount;
    private boolean principalAjustment;
    @JsonIgnore //139592509318550167
    private String modelTrxAjustment = "139592509318550167";
    @JsonIgnore //139412026762534824
    private String modelTrxWidthdrawal = "139412026762534824";
}
