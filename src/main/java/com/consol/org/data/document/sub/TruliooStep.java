package com.consol.org.data.document.sub;

import lombok.Data;

import java.util.List;

@Data
public class TruliooStep {

    private String transactionType;
    private String result;
    private String transactionRecordId;
    private String stepName;
    private String transactionId;
    private Long timestamp;
    private List<TruliooInputField> inputFields;
    private List<Object> errors;
    private TruliooRule rule;
    private List<TruliooDatasourceResult> datasourceResults;

}
