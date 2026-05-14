package com.sample.test.common.monitoring.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class MonitoringMenuRequest {

    private String menuName;
    private Integer price;
    private String description;
}
