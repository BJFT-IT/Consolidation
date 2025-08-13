package com.consol.org.data.document.sub;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Data
public class TransactionFilters {

    @JsonFormat(pattern = "dd MMM yyyy HH:mm:ss")
    private LocalDateTime from;

    @JsonFormat(pattern = "dd MMM yyyy HH:mm:ss")
    private LocalDateTime to;

    private String canal = "";
    private String userId = "";
    private String userPhone = "";
    private String beneficiaryAccount = "";
    private String agencyCode = "";
    private String groupName = "";
    private String serviceName = "";
    private String operationCode = "";
    private String operationId = "";
    private String sourceCountryIso2code = "";
    private String destinationCountryIso2code = "";
    private String sourceCurrencyCode = "";
    private String destinationCurrencyCode = "";
    private String providerCode = "";
    private String status = "";
    private String state = "";
    private String sim = "";
    private String transactionNo = "";
    private String destination = "";
    private List<String> destinations = new ArrayList<>();
    private String senderPhone = "";
    private Set<String> agencyCodes = new HashSet<>();
    private String transactionUserPhone = "";

}

