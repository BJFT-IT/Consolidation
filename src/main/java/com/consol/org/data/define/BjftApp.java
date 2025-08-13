package com.consol.org.data.define;

import lombok.Getter;

@Getter
public enum BjftApp {
    DIASPO, LOCAL, AGENCY,
    ;

    public static BjftApp resolve(String app) {
        BjftApp bjftApp = DIASPO;
        for (BjftApp ba : values()) {
            if(ba.name().equalsIgnoreCase(app)) {
                bjftApp = ba;
                break;
            }
        }
        return bjftApp;
    }

}
