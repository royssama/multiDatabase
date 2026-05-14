package com.sample.test.kfc.r.tr.trb.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class RTrbMenuRequest {

    private String menuName;
    private Integer price;
    private String description;
}
