package com.consol.org.data.define;

import lombok.Getter;

@Getter
public enum MovementType {
    RECEPTION, ADJUST_BY_INCREASING, ADJUST_BY_DECREASING, ORDER, ORDER_DECLINED, ORDER_DELIVERED
}
