package com.consol.org.data.document;

import com.consol.org.data.define.BjftState;
import com.consol.org.data.document.sub.DocumentAuditing;
import com.consol.org.data.document.sub.PackClientDTO;
import com.consol.org.data.document.sub.UserForSelectDTO;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@EqualsAndHashCode(callSuper = true)
@Data
@Document(collection = "clt_subscription_history")
public class SubscriptionHistory extends DocumentAuditing {

    @Id
    private String id;
    private BigDecimal amount;
    private BigDecimal consumption;
    private BjftState state = BjftState.ON;
    private LocalDateTime endDate;
    private String comment;
    private String transactionNo;
    private UserForSelectDTO user;
    private PackClientDTO subscriptionPackage;

    //New fields to notify users of their subscription consumption
    private Boolean notifiedForPercent;
    private Boolean notifiedForLimit;

}
