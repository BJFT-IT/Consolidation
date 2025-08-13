package com.consol.org.data.document.sub;

import com.consol.org.data.document.WalletAccount;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.mongodb.core.mapping.DBRef;

import java.util.Objects;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class AccountWrapper {

    private String country;

    @DBRef
    private WalletAccount principalAccount;

    @DBRef
    private WalletAccount commissionAccount;

    @DBRef
    private WalletAccount cashAccount;

    public AccountWrapper(WalletAccount principalAccount, WalletAccount commissionAccount) {
        this.principalAccount = principalAccount;
        this.commissionAccount = commissionAccount;
    }

    public AccountWrapper(WalletAccount principalAccount, WalletAccount commissionAccount, WalletAccount cashAccount) {
        this.principalAccount = principalAccount;
        this.commissionAccount = commissionAccount;
        this.cashAccount = cashAccount;
    }

    @Override
    public boolean equals(Object object) {
        if(object instanceof AccountWrapper) {
            AccountWrapper accountWrapper = (AccountWrapper) object;
            return this.principalAccount.equals(accountWrapper.getPrincipalAccount())
                    && this.commissionAccount.equals(accountWrapper.getCommissionAccount())
                    && this.cashAccount.equals(accountWrapper.getCashAccount());
        }

        return false;
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.principalAccount.getId(), this.commissionAccount.getId(), this.cashAccount.getId());
    }

}
