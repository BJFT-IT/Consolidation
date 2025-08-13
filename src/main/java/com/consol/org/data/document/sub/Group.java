package com.consol.org.data.document.sub;

import com.consol.org.data.define.BjftPeriodicity;
import com.consol.org.data.define.BjftState;
import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.DBRef;
import org.springframework.data.mongodb.core.mapping.Document;

import java.math.BigDecimal;
import java.util.*;

@Data
@Document(collection = "clt_group")
public class Group extends DocumentAuditing {

    @Id
    private String id;
    @Indexed(unique = true, name = "group_name_index")
    private String name;
    private String description;

    private Map<String, TreeMap<BjftPeriodicity, BigDecimal>> periodicCeilingMap = new HashMap<>();

    private BjftState state = BjftState.ACTIVATED;
    private String enterprise = "@fric Remit";

    @DBRef
    private PricingTemplate pricingTemplate;

    private List<RoleDTO> roles = new ArrayList<>();//miroir de ce qu'il y a dans keycloak (token)

    @Override
    public boolean equals(Object object) {
        if(object instanceof Group) {
            Group group = (Group) object;
            return Objects.equals(this.getId(), group.getId()) || Objects.equals(this.getName(), group.getName());
        }

        return false;
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id, this.name);
    }

}
