package com.sample.test.kfc.b.tr.trb.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class BTrbMenuRequest {

    private String menuName;
    private Integer price;
    private String description;
}
