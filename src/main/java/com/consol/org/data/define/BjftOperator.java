package com.consol.org.data.define;

import lombok.Getter;

@Getter
public enum BjftOperator {

    ORANGE,
    MTN,
    NEXTTEL,
    //YOOMEE,
    CAMTEL,
    MOOV,
    VODAFONE,
    MPESA,
    AIRTELTIGO,
    AIRTEL,
    EU,//even it's not a real operator, it will help us the manager dynamism at the frontend en
    FREE,
    FREETIGO,
    EMONEY,
    CELLCOM,
    UNKNOWN,
    WAVE,
    TOGOCEL
    ;


    BjftOperator() {}

}
