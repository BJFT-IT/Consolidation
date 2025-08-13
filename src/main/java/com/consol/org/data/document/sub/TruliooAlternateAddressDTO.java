package com.consol.org.data.document.sub;

import lombok.Data;

@Data
public class TruliooAlternateAddressDTO {

    public String fullAddress;
    public String street;
    public String city;
    public String stateProvince;
    public String country;
    public String zipCode;

}