package com.consol.org.data.document.sub;

import lombok.Data;
import lombok.EqualsAndHashCode;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;

@EqualsAndHashCode(callSuper = true)
@Data
@Document(collection = "clt_pricing_template")
public class PricingTemplate extends DocumentAuditing {

    @Id
    private String id;
    @Indexed(unique = true, name = "pricing_template_label_index")
    private String label;
    private String description;

}
