package com.consol.org.data.document.sub;

import lombok.Data;

@Data
public class TruliooAddressDTO {

    private String fullAddress;
    private String street;
    private String city;
    private String stateProvince;
    private String country;
    private String zipCode;

}
