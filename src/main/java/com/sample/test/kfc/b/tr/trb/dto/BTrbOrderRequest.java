package com.sample.test.kfc.b.tr.trb.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class BTrbOrderRequest {

    private String menuName;
    private Integer quantity;
    private String orderStatus;
}
