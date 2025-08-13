package com.consol.org.data.document.sub;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

@EqualsAndHashCode(callSuper = true)
@Data
@ToString(callSuper = true)
public class EndpointDTO extends DocumentAuditing {

    private String id;
    private String path;
    private String description;

}
