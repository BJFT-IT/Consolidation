package com.consol.org.data.document.sub;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;

import java.time.LocalDateTime;

@Data
public class DocumentAuditing {

    @CreatedDate
    @JsonFormat(pattern = "dd MMM yyyy HH:mm:ss")
    protected LocalDateTime createdAt;

    @LastModifiedDate
    @JsonFormat(pattern = "dd MMM yyyy HH:mm:ss")
    protected LocalDateTime updatedAt;

    @JsonProperty(access = JsonProperty.Access.READ_ONLY)
    protected String createdBy;//to handle with validators

    @JsonProperty(access = JsonProperty.Access.READ_ONLY)
    protected String updatedBy;//to handle with validators

    public void modifiedBy(PrincipalUser principalUser, boolean updated) {
        if(principalUser == null) return;

        String uname = principalUser.getName() + "[" + principalUser.getUsername() + "]";
        if (!updated) {
            this.createdBy = uname;
        }
        this.updatedBy = uname;
    }

    public void modifiedBy(String name, boolean updated) {
        if (!updated) {
            this.createdBy = name;
        }
        this.updatedBy = name;
    }

}
