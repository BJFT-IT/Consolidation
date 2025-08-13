package com.consol.org.data.document.sub;

import lombok.Data;

@Data
public class VerifierResult<IDV, DocV> {
    private IDV idv;
    private DocV docV;
}
