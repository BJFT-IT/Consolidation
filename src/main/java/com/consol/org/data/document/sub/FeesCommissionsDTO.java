package com.consol.org.data.document.sub;

import lombok.Data;

import java.math.BigDecimal;

@SuppressWarnings("unused")
@Data
public class FeesCommissionsDTO {

    private BigDecimal fees;
    private BigDecimal commissions;

    private BigDecimal tva;
    private BigDecimal feesAmountTVA;
    private BigDecimal feesAmountHT;
    private BigDecimal feesAmountTTC;

    public FeesCommissionsDTO() {
        this.fees = BigDecimal.ZERO;
        this.commissions = BigDecimal.ZERO;
    }

    public FeesCommissionsDTO(BigDecimal fees, BigDecimal commissions) {
        this.fees = fees;
        this.feesAmountTTC = this.fees;
        this.commissions = commissions;
    }

    @SuppressWarnings("BigDecimalMethodWithoutRoundingCalled")
    public void computeWith(BigDecimal tva) {
        if(tva == null) tva = BigDecimal.ZERO;

        this.tva           = tva;
        this.feesAmountTTC = this.fees;
        this.feesAmountHT  = this.feesAmountTTC.divide(BigDecimal.ONE.add(tva.divide(BigDecimal.valueOf(100))));
        this.feesAmountTVA = this.feesAmountTTC.subtract(this.feesAmountHT);
    }

}