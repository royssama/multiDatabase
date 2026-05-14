package com.sample.test.common.monitoring.mapper;

import com.sample.test.common.monitoring.dto.MonitoringOrder;
import java.util.List;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

@Mapper
public interface MonitoringOrderMapper {

    List<MonitoringOrder> findAll();

    MonitoringOrder findById(@Param("id") Long id);

    int insert(MonitoringOrder order);

    int update(MonitoringOrder order);

    int deleteById(@Param("id") Long id);
}
