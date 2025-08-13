package com.consol.org.data.document.sub;

import com.plaid.client.model.AccountSubtype;
import com.plaid.client.model.AccountType;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
public class PlaidIdentityMatchScore {

    private String accountId;
    private String name;
    private String officialName;
    private AccountType type;
    private AccountSubtype subtype;

    private NameMatchScore legalName;
    private PhoneNumberMatchScore phoneNumber;
    private EmailAddressMatchScore emailAddress;
    private AddressMatchScore address;

    @Data
    @AllArgsConstructor
    @NoArgsConstructor
    public static class NameMatchScore {
        private Double score;
        private Object bankName;
    }

    @Data
    @AllArgsConstructor
    @NoArgsConstructor
    public static class PhoneNumberMatchScore {
        private Double score;
        private Object bankPhoneNumber;
    }

    @Data
    @AllArgsConstructor
    @NoArgsConstructor
    public static class EmailAddressMatchScore {
        private Double score;
        private Object bankEmail;
    }

    @Data
    @AllArgsConstructor
    @NoArgsConstructor
    public static class AddressMatchScore {
        private Double score;
        private Object bankAddress;
    }

}
