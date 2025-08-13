package com.consol.org.data.document.sub;

import com.consol.org.data.define.BjftAccountType;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class WalletAccountDTO {

    private String id;
    private String accountNumber;
    private BjftAccountType type;
    private boolean debtor;//can be negative ?
    private BigDecimal balance;
    private BigDecimal availableBalance;
    private String currency;

}
