package com.consol.org.data.document.sub;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
public class TruliooInputField {

    @JsonProperty("FieldName") 
    public String fieldName;

    @JsonProperty("Value")
    public String value;

}