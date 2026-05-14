package com.sample.test.kfc.d.tr.tra.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DTraOrder {

    private Long id;
    private String menuName;
    private Integer quantity;
    private String orderStatus;
}
