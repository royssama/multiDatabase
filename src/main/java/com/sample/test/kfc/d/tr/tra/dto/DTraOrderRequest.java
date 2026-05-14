package com.sample.test.kfc.d.tr.tra.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class DTraOrderRequest {

    private String menuName;
    private Integer quantity;
    private String orderStatus;
}
