package com.consol.org.data.document.sub;

import com.consol.org.data.define.BjftState;
import com.consol.org.data.define.CheckoutCardType;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.Objects;

@Data
public class CheckoutCard extends DocumentAuditing {

    private String id;
    private String type;//Must be always "card"
    private String instrumentId;
    private String customerId;
    private LocalDateTime expiresOn;
    private Integer expiryMonth;
    private Integer expiryYear;
    private String scheme;
    private String schemeLocal;
    private String last4;
    private String bin;
    private CheckoutCardType cardType;
    private String cardCategory;
    private String issuer;
    private String issuerCountry;
    private String productId;
    private String productType;
    private String preferredScheme;
    private String name;
    private CheckoutPhoneDTO phone;
    private CheckoutAddressDTO address;
    private BjftState state;
    private CheckoutIdentityMatchScore checkoutIdentityMatchScore;

    public void state() {
        if(this.checkoutIdentityMatchScore == null) {
            this.state = BjftState.NOT_APPROVED;
        }
        else if(this.checkoutIdentityMatchScore.getNameScore() >= 95
                || this.checkoutIdentityMatchScore.getPhoneScore() == 100
                || this.checkoutIdentityMatchScore.getAddressScore() >= 95) {
            this.state = BjftState.APPROVED;
        }
        else {
            this.state = BjftState.NOT_APPROVED;
        }
    }

    @Override
    public boolean equals(Object object) {
        if(object instanceof CheckoutCard) {
            CheckoutCard checkoutCard = (CheckoutCard) object;
            return Objects.equals(this.getScheme(), checkoutCard.getScheme()) && Objects.equals(this.getBin(), checkoutCard.getBin())
                    && Objects.equals(this.getLast4(), checkoutCard.getLast4());
        }

        return false;
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id, this.instrumentId, this.scheme, this.bin, this.last4);
    }

}
