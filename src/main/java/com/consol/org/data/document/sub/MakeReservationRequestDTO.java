package com.consol.org.data.document.sub;

import com.consol.org.utility.mutex.MutexKey;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

@EqualsAndHashCode(callSuper = true)
@Data
@ToString(callSuper = true)
public class MakeReservationRequestDTO extends BaseRequestDTO {

    private String transactionNo;
    private SampleAccountWrapperDTO sourceAccountWrapper;
    private SampleAccountWrapperDTO destinationAccountWrapper;
    private SampleAccountWrapperDTO providerAccountWrapper;

    private RateAdjustmentDTO rateAdjustment;
    private String target;//Or destination/reference, it can be the beneficiary's phone number or account number
    private String userPhone;//Used only when the user is not the direct initiator of the request
    private boolean dontCheckUserBalance;//Do not check the customer balance at the time of booking

    public MutexKey getMutexKey() {
        MutexKey mutexKey = new MutexKey();

        if(this.sourceAccountWrapper != null) {
            mutexKey.setSource(this.sourceAccountWrapper.getPrincipalAccount());
        }

        if(this.destinationAccountWrapper != null) {
            mutexKey.setDestination(this.destinationAccountWrapper.getPrincipalAccount());
        }

        if(this.providerAccountWrapper != null) {
            mutexKey.setProvider(this.providerAccountWrapper.getPrincipalAccount());
        }

        return mutexKey;
    }

}
