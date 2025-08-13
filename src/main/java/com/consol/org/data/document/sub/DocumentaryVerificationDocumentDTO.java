package com.consol.org.data.document.sub;

import com.plaid.client.model.DocumentAnalysis;
import com.plaid.client.model.DocumentStatus;
import com.plaid.client.model.PhysicalDocumentExtractedData;
import lombok.Data;

@Data
public class DocumentaryVerificationDocumentDTO {

    private DocumentStatus status;
    private Integer attempt;
    private PhysicalDocumentExtractedData extractedData;
    private DocumentAnalysis analysis;

}
