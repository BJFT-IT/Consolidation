package com.consol.org.data.document.sub;

import lombok.Data;

import java.util.List;

@Data
public class TruliooDocVResponseDTO {

    private String experienceTransactionId;
    private String status;
    private List<TruliooStep> steps;
    private String transactionResult;

    //New Fields
    private String transactionId;
    private String dataVendorSessionId;
    private String timeOfTransaction;
    private List<String> errors;
    private List<TruliooIndicatorDTO> indicators;
    private TruliooPersonDTO person;
    private TruliooDocumentDTO document;
    //private TruliooImagesDTO images

}
