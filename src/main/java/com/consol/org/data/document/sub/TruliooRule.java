package com.consol.org.data.document.sub;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
public class TruliooRule {

    @JsonProperty("RuleName")
    public String ruleName;

    @JsonProperty("Note")
    public String note;

}