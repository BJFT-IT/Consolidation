package com.consol.org.data.document.sub;

import com.consol.org.utility.BjftUtils;
import lombok.Data;

import java.util.Collection;

@Data
public class City {

    private String id = BjftUtils.myId();
    private String name;
    private String code;
    private String description;
    private Collection<Quarter> quarters;

}
