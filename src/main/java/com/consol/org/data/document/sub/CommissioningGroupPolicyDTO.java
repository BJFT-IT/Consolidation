package com.consol.org.data.document.sub;

import lombok.Data;
import lombok.EqualsAndHashCode;

import java.math.BigDecimal;
import java.util.List;

@EqualsAndHashCode(callSuper = true)
@Data
public class CommissioningGroupPolicyDTO extends DocumentAuditing {

    private String id;
    private String code;
    private BigDecimal volumeToBeSentByUserToEarnCom;
    private BigDecimal userCommissionToEarn;
    private BigDecimal volumeToBeSentByUserForAmbassadorToEarnCom;
    private BigDecimal ambassadorCommissionToEarn;
    private List<CGroupInterval> intervals;

}
