package com.sample.test.kfc.a.tr.tra.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ATraOrderRequest {

    private String menuName;
    private Integer quantity;
    private String orderStatus;
}
