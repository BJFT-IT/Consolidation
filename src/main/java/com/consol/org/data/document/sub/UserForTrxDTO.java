package com.consol.org.data.document.sub;

import lombok.Data;

@Data
public class UserForTrxDTO {

    private String id;
    private String name;
    private String phone;
    private String email;
    private String currency;
    private String externalId;
    private String lang;
    private Location location;
    private boolean weTrustYou;
    private boolean identityVerified;
    private boolean documentVerified;
    private boolean ambassador;

    public String getAuthor() {
        return this.name +  " [" + this.phone + "]";
    }

}
