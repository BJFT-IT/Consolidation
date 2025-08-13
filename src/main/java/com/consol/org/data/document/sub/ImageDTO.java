package com.consol.org.data.document.sub;

import lombok.Data;

@Data
public class ImageDTO {

    private byte[] bytes;
    private long size;
    private String contentType;

}
