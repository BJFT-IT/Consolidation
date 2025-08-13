package com.consol.org.data.document.sub;

import com.consol.org.utility.BjftUtils;
import lombok.Data;

@Data
public class Quarter {

    private String id = BjftUtils.myId();
    private String code;
    private String name;
    private String description;

}
