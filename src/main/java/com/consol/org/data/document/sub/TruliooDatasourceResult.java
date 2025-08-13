package com.consol.org.data.document.sub;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.trulioo.normalizedapi.model.AppendedField;
import com.trulioo.normalizedapi.model.DatasourceField;
import lombok.Data;

import java.util.List;

@Data
public class TruliooDatasourceResult {

    @JsonProperty("DatasourceName")
    public String datasourceName;

    @JsonProperty("DatasourceFields")
    public List<DatasourceField> datasourceFields;

    @JsonProperty("AppendedFields")
    public List<AppendedField> appendedFields;

    @JsonProperty("Errors")
    public List<Error> errors;

    @JsonProperty("FieldGroups")
    public List<Object> fieldGroups;

}