package com.consol.org.data.document.sub;

import lombok.Data;
import lombok.ToString;

import java.util.Objects;

@Data
@ToString(callSuper = true)
public class RoleDTO {

    private String id;
    private String name;
    private String description;
    private boolean composite;
    private boolean clientRole;
    private String containerId;

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof RoleDTO)) return false;
        RoleDTO that = (RoleDTO) o;
        return Objects.equals(this.getId(), that.getId());
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id, this.name);
    }

}
