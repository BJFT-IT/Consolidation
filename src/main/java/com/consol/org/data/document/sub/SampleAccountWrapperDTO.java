package com.consol.org.data.document.sub;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class SampleAccountWrapperDTO {

    private String principalAccount;
    private String commissionAccount;
    private String cashAccount;

    public SampleAccountWrapperDTO(String principalAccount, String commissionAccount) {
        this.principalAccount = principalAccount;
        this.commissionAccount = commissionAccount;
    }

}
