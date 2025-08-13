package com.consol.org.data.document.sub;


import com.consol.org.data.define.BjftStatus;
import lombok.Data;

import java.util.List;
import java.util.Map;

@Data
public class OperationForTrxDTO {

    private String id;
    private String name;
    private String code;
    private String cancelCode;
    private boolean financialImpact;
    private boolean smsToSource;
    private boolean mailToSource;
    private boolean oneSignalToSource;
    private boolean smsToDestination;
    private boolean mailToDestination;
    private boolean oneSignalToDestination;
    private boolean ceilingAction;
    private boolean subscriptionAction;
    private boolean endValidationDateAction;
    private boolean impactPromoCode;

    private NotificationTemplateForTrxDTO notificationTemplate;
    private EndpointDTO endpoint;
    private List<BjftStatus> cancelStatus;
    private List<BjftStatus> replayStatus;
    private Map<String, String> labels;

    public String label() {
        return this.name + " (" + this.code + ")";
    }

}
