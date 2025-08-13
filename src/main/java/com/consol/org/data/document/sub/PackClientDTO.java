package com.consol.org.data.document.sub;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import lombok.ToString;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Data
@ToString(callSuper = true)
public class PackClientDTO implements Comparable<PackClientDTO> {

    private String id;
    private String code;
    private String label;
    private boolean investment;
    private BigDecimal inf;
    private BigDecimal sup;
    private PackageAmount packageAmount;
    private String currency;
    private String description;
    private List<PackageBankCardDTO> packageBankCards;

    @JsonFormat(shape = JsonFormat.Shape.STRING)
    private LocalDateTime startDate = LocalDateTime.now();

    @JsonFormat(shape = JsonFormat.Shape.STRING)
    private LocalDateTime endDate;

    @Override
    public int compareTo(PackClientDTO o) {
        return this.packageAmount.getAmount().compareTo(o.getPackageAmount().getAmount());
    }

}
