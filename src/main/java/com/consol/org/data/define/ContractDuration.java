package com.consol.org.data.define;

import lombok.Getter;

@Getter
public enum ContractDuration {
    ONE_MONTH(1),
    THREE_MONTH(3),
    SIX_MONTH(6),
    TWELVE_MONTH(12),
    TWENTY_FOUR_MONTH(24);

    private final int value;

    ContractDuration(int value) {
        this.value = value;
    }

}
