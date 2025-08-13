package com.consol.org.data.document;

import com.consol.org.data.define.BjftAccountType;
import com.consol.org.data.document.sub.DocumentAuditing;
import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;

import java.math.BigDecimal;
import java.util.Objects;

@Data
@Document(collection = "clt_wallet_account")
public class WalletAccount extends DocumentAuditing {

    @Id
    private String id;
    @Indexed(unique = true, name = "wa_accountNumber_index")
    private String accountNumber;
    private BjftAccountType type;
    private boolean debtor;//can be negative ?
    private BigDecimal balance;
    private BigDecimal availableBalance;
    private String currency;

    @Override
    public boolean equals(Object object) {
        if(object instanceof WalletAccount) {
            WalletAccount walletAccount = (WalletAccount) object;
            return Objects.equals(this.getId(), walletAccount.getId())
                    || Objects.equals(this.accountNumber, walletAccount.getAccountNumber());
        }

        return false;
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id, this.accountNumber);
    }
}

