package com.consol.org.data.define;

import lombok.Getter;

@Getter
public enum BjftMonth {
    JANUARY, FEBRUARY, MARCH, APRIL, MAY, JUNE, JULY, AUGUST, SEPTEMBER, OCTOBER, NOVEMBER, DECEMBER;

    public static BjftMonth resolve(String name) {
        BjftMonth monthMatched = null;
        for (BjftMonth month : values()) {
            if(month.name().equals(name)) {
                monthMatched = month;
                break;
            }
        }
        return monthMatched;
    }

}
