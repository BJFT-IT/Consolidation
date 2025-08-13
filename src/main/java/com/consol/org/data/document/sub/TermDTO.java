package com.consol.org.data.document.sub;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class TermDTO {

    private LocalDateTime from;
    private LocalDateTime to;

}
