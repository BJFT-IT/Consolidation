package com.consol.org.data.document;

import com.consol.org.data.define.BjftStatus;
import com.consol.org.data.define.EventStatus;
import com.consol.org.data.document.sub.DocumentAuditing;
import com.consol.org.data.document.sub.FeesCommissionsDTO;
import com.consol.org.data.document.sub.MakeReservationRequestDTO;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;

import java.math.BigDecimal;

@EqualsAndHashCode(callSuper = true)
@Data
@Document(collection = "clt_make_reservation")
public class MakeReservation extends DocumentAuditing {

    @Id
    private String id;

    @Indexed(name = "make_reservation_transaction_no_index")
    private String transactionNo;

    private String user;
    private String operation;
    private BigDecimal amount;
    private String target;
    private BjftStatus status;
    private EventStatus eventStatus;
    private String message;
    private FeesCommissionsDTO feesCommissions;
    private MakeReservationRequestDTO makeReservationRequest;

}
