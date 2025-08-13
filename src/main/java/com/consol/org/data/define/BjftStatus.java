package com.consol.org.data.define;

import lombok.Getter;

@Getter
public enum BjftStatus {
    SUCCESS,
    FAILED,
    PENDING,
    PROCESSING,
    CANCELED,
    EXPIRED,
    INTERRUPTED,
    REPLAY,
    READY_TO_PLAY,
    DUPLICATED,
    INITIATED,
    WAITING//En attente de la génération de deux transactions
}
