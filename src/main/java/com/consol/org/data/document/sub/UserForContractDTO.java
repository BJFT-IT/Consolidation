package com.consol.org.data.document.sub;

import lombok.Data;

import java.util.Objects;

@Data
public class UserForContractDTO {

    private String id;
    private String name;
    private String phone;
    private String currency;
    private Location location;
    private boolean ambassador;

    public String getAuthor() {
        return this.name +  " [" + this.phone + "]";
    }

    @Override
    public boolean equals(Object object) {
        if(object instanceof UserForContractDTO) {
            UserForContractDTO userForContractDTO = (UserForContractDTO) object;
            return Objects.equals(this.getId(), userForContractDTO.getId());
        }

        return false;
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

}
