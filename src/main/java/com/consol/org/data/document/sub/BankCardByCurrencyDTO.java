package com.consol.org.data.document.sub;

import com.fasterxml.jackson.annotation.JsonIgnore;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.List;

@EqualsAndHashCode(callSuper = true)
@Data
public class BankCardByCurrencyDTO extends DocumentAuditing implements Comparable<BankCardByCurrencyDTO> {

    private String id;
    private String code;
    private String name;
    private String description;
    private boolean visible;
    private CardPrice cardPrice;

    @JsonIgnore
    private List<CardPrice> cardPrices;

    @Override
    public int compareTo(BankCardByCurrencyDTO o) {
        return this.cardPrice.getPrice().compareTo(o.getCardPrice().getPrice());
    }

}
