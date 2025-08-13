package com.consol.org.data.document.sub;

import com.trulioo.normalizedapi.model.Record;
import com.trulioo.normalizedapi.model.ServiceError;
import lombok.Data;

import java.util.List;

@Data
public class TruliooIdvResponseDTO {

    private String transactionID;
    private String countryCode;
    private String productName;
    private Record record;
    private String customerReferenceID;
    private List<ServiceError> errors;

}
