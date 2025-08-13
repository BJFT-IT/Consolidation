package com.consol.org.data.document.sub;

import com.consol.org.data.define.BjftState;
import lombok.Data;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@Data
public class PlaidAccount extends DocumentAuditing {

    private String id;
    private String accessToken;
    private String itemId;
    private BjftState state;
    private String country;
    private List<PlaidIdentityMatchScore> plaidIdentityMatchScores = new ArrayList<>();

    public void state() {
        boolean flag = false;
        for (PlaidIdentityMatchScore plaidIdentityMatchScore : this.plaidIdentityMatchScores) {
            if((plaidIdentityMatchScore.getLegalName() != null && plaidIdentityMatchScore.getLegalName().getScore() >= 95)
                    || (plaidIdentityMatchScore.getPhoneNumber() != null && plaidIdentityMatchScore.getPhoneNumber().getScore() == 100)
                    || (plaidIdentityMatchScore.getEmailAddress() != null && plaidIdentityMatchScore.getEmailAddress().getScore() == 100)
                    || (plaidIdentityMatchScore.getAddress() != null && plaidIdentityMatchScore.getAddress().getScore() >= 95)) {
                this.state = BjftState.APPROVED;
                flag = true;
                break;
            }
        }

        if(!flag) this.state = BjftState.NOT_APPROVED;
    }

    @Override
    public boolean equals(Object object) {
        if(object instanceof PlaidAccount) {
            PlaidAccount plaidAccount = (PlaidAccount) object;
            return Objects.equals(this.accessToken, plaidAccount.getAccessToken());
        }

        return false;
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.accessToken, this.itemId);
    }

}
