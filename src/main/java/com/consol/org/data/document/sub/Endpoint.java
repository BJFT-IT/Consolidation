package com.consol.org.data.document.sub;

import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;

@EqualsAndHashCode(callSuper = true)
@Data
@ToString(callSuper = true)
@AllArgsConstructor
@NoArgsConstructor
@Document(collection = "clt_endpoint")
public class Endpoint extends DocumentAuditing {

    @Id
    private String id;
    @Indexed(unique = true, name = "endpoint_path_index")
    private String path;
    private String description;

}
