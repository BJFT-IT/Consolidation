package com.consol.org.data.document.sub;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class FluxData {

    private BigDecimal value;
    private String transactionNo;

}
