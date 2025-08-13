package com.consol.org.data.document.sub;

import lombok.Data;

@Data
public class TruliooDocumentDTO {

    private String documentCountry;
    private String issueDate;
    private String expirationDate;
    private String documentType;
    private String primaryDocumentId;
    private String secondaryDocumentId;
    private String tertiaryDocumentId;
    private String quaternaryDocumentId;
    private String alternateDocumentNumber1;
    private String alternateDocumentNumber2;
    private String alternateDocumentNumber3;
    private String alternateDocumentNumber4;
    private String alternateExpiryDate;
    private String alternateIssueDate;

}