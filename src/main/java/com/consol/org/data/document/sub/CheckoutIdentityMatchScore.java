package com.consol.org.data.document.sub;

import lombok.Data;

@Data
public class CheckoutIdentityMatchScore {

    private double nameScore;
    private double phoneScore;
    private double addressScore;

}
