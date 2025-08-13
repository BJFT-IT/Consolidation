package com.consol.org.data.document.sub;

import lombok.Data;

@Data
public class PhoneSimCard {

    private String simNumber;
    private String groupSim;
    private String simName;
    private String simRegistrationName;
    private String simOperator;
    //private String simPinCode
    private String currency;
    private double simMainBalance;
    private double simSecondBalance;
    //private List<String> services
    private String lastUpdate;

}