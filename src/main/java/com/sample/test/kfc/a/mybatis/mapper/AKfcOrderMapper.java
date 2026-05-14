package com.sample.test.kfc.a.mybatis.mapper;

import com.sample.test.kfc.a.mybatis.dto.AKfcOrder;
import java.util.List;
import org.apache.ibatis.annotations.Param;

public interface AKfcOrderMapper {

    List<AKfcOrder> findAll();

    AKfcOrder findById(@Param("id") Long id);

    int insert(AKfcOrder order);

    int update(AKfcOrder order);

    int deleteById(@Param("id") Long id);
}
