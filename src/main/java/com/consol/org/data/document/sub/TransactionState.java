package com.consol.org.data.document.sub;

import com.consol.org.data.define.BjftState;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class TransactionState {

    private BjftState state;
    private String author;

    private LocalDateTime createdAt = LocalDateTime.now();
    private LocalDateTime updatedAt = LocalDateTime.now();

}
