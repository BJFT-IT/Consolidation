package com.consol.org.data.document.sub;

import lombok.Data;

@Data
public class UserForSelectDTO {

    private String id;
    private String name;
    private String phone;
    private String currency;
    private Location location;
    private boolean ambassador;
    private ImageDTO image;
    private AccountWrapperDTO accountWrapper;

}
