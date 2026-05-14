package com.sample.test.kfc.b.tr.trb.mapper;

import com.sample.test.kfc.b.tr.trb.dto.BTrbOrder;
import java.util.List;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

@Mapper
public interface BTrbOrderMapper {

    List<BTrbOrder> findAll();

    BTrbOrder findById(@Param("id") Long id);

    int insert(BTrbOrder order);

    int update(BTrbOrder order);

    int deleteById(@Param("id") Long id);
}
