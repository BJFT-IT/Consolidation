package com.consol.org.data.document.sub;

import com.plaid.client.model.IdentityVerificationStatus;
import com.plaid.client.model.IdentityVerificationStepSummary;
import com.plaid.client.model.KYCCheckDetails;
import lombok.Data;

@Data
public class PlaidIdvResponseDTO {

    private String id;
    private String clientUserId;
    private KYCCheckDetails kycCheck;
    private IdentityVerificationStatus status;
    private IdentityVerificationStepSummary steps;
    private String watchlistScreeningId;

}
