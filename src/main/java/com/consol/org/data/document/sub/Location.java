package com.consol.org.data.document.sub;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class Location {

    private String zipCode;
    private String streetName;
    private String country;
    private String buildingNo;
    private String apartment;
    private String city;
    private String province;

    @JsonProperty(access = JsonProperty.Access.READ_ONLY)
    private LocalDateTime startDate = LocalDateTime.now();

    @JsonProperty(access = JsonProperty.Access.READ_ONLY)
    private LocalDateTime endDate;

    public void trim() {
        this.zipCode = this.zipCode != null ? this.zipCode.trim() : null;
        this.streetName = this.streetName != null ? this.streetName.trim() : null;
        this.country = this.country != null ? this.country.trim() : null;
        this.buildingNo = this.buildingNo != null ? this.buildingNo.trim() : null;
        this.apartment = this.apartment != null ? this.apartment.trim() : null;
        this.city = this.city != null ? this.city.trim() : null;
        this.province = this.province != null ? this.province.trim() : null;
    }

}
