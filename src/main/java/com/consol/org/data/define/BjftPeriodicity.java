package com.consol.org.data.define;

import lombok.Getter;

@Getter
public enum BjftPeriodicity {
    DAILY,
    WEEKLY,
    MONTHLY,
    QUARTERLY,
    BIANNUALLY,
    ANNUALLY;

    public static BjftPeriodicity resolve(String name) {
        BjftPeriodicity bjftPeriodicity = null;
        for (BjftPeriodicity periodicity : values()) {
            if(periodicity.name().equals(name)) {
                bjftPeriodicity = periodicity;
                break;
            }
        }
        return bjftPeriodicity;
    }

}
