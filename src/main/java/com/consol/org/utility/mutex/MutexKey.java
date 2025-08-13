package com.consol.org.utility.mutex;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class MutexKey {

    private String source;
    private String destination;
    private String provider;

}
