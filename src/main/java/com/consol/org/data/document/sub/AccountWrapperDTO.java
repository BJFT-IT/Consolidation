package com.consol.org.data.document.sub;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class AccountWrapperDTO {

    private String country;
    private WalletAccountDTO principalAccount;
    private WalletAccountDTO commissionAccount;
    private WalletAccountDTO cashAccount;

}
