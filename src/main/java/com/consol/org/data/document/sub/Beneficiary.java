package com.consol.org.data.document.sub;

import com.consol.org.utility.BjftUtils;
import lombok.Data;

import java.util.Objects;

@Data
public class Beneficiary {

    private String id = BjftUtils.myId();
    private String name;
    private String account;//can be a WALLET OR BANK ACCOUNT NUMBER
    private String operation;//Canal used to create the beneficiary : an operation type of the system
    private String country;//Country where beneficiary live.
    private String phone;

    @Override
    public boolean equals(Object object) {
        if(object instanceof Beneficiary) {
            Beneficiary beneficiary = (Beneficiary) object;
            return Objects.equals(this.getId(), beneficiary.getId())
                    || (Objects.equals(this.getAccount(), beneficiary.getAccount())
                    && Objects.equals(this.getOperation(), beneficiary.getOperation()));
        }

        return false;
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id, this.account, this.operation);
    }

}
