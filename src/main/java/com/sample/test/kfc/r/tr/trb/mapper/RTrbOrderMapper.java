package com.sample.test.kfc.r.tr.trb.mapper;

import com.sample.test.kfc.r.tr.trb.dto.RTrbOrder;
import java.util.List;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

@Mapper
public interface RTrbOrderMapper {

    List<RTrbOrder> findAll();

    RTrbOrder findById(@Param("id") Long id);

    int insert(RTrbOrder order);

    int update(RTrbOrder order);

    int deleteById(@Param("id") Long id);
}
