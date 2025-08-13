package com.consol.org.data.document.sub;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class PurchaseOrderLine {

    private String itemCode;
    private double quantityOrdered;

    @Schema(hidden = true)
    private String itemName;

    @Schema(hidden = true)
    private String measureUnit = "piece";//I have only one piece left for this type of card.

    @Schema(hidden = true)
    private BigDecimal unitPrice;

    @Schema(hidden = true)
    private BigDecimal amount;//= quantityOrdered * unitPrice

}
