package com.consol.org.data.document;


import com.consol.org.data.define.BjftAccountDirection;
import com.consol.org.data.define.BjftState;
import com.consol.org.data.document.sub.AccountingScheme;
import com.consol.org.data.document.sub.DocumentAuditing;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.DBRef;
import org.springframework.data.mongodb.core.mapping.Document;

import java.math.BigDecimal;

@EqualsAndHashCode(callSuper = true)
@Data
@Document(collection = "clt_accounting_journal")
public class AccountingJournal extends DocumentAuditing {

    @Id
    private String id;

    @DBRef
    private WalletAccount walletAccount;

    private BigDecimal balance;

    private BjftAccountDirection direction;
    private BigDecimal amount;

    private BigDecimal balanceBefore;//for available balance
    private BigDecimal balanceAfter;//for available balance

    private String xuser;

    private AccountingScheme accountingScheme;
    private BjftState state;

    @Indexed(name = "accounting_journal_transaction_no_index")
    private String transactionNo;

}

