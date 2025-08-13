package com.consol.org.data.document.sub;

import lombok.Data;

@Data
public class TruliooPersonDTO {

    private String fullName;
    private String firstName;
    private String lastName;
    private String dateOfBirth;
    private String gender;
    private String countryOfOrigin;
    private String citizenship;
    private TruliooAddressDTO address;
    private String alternateFirstName;
    private String alternateLastName;
    private String alternateMiddleName;
    private String alternateFullName;
    private String alternateAddressLine1;
    private String alternateAddressLine2;
    private String alternateDateOfBirth;
    private TruliooAlternateAddressDTO alternateAddress;

}