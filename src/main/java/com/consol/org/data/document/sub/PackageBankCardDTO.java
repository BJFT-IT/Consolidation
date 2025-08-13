package com.consol.org.data.document.sub;

import lombok.Data;

@Data
public class PackageBankCardDTO {

    private BankCardByCurrencyDTO bankCard;
    private double quantity = 1;//default

}
