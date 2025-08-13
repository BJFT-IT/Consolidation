package com.consol.org.data.document.sub;

import lombok.Data;
import lombok.EqualsAndHashCode;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.ArrayList;
import java.util.List;

@EqualsAndHashCode(callSuper = true)
@Data
@Document(collection = "clt_countries_group")
public class CountriesGroup extends DocumentAuditing {

    @Id
    private String id;

    @Indexed(unique = true, name = "name_index")
    private String name;

    private List<String> countries = new ArrayList<>();

}
