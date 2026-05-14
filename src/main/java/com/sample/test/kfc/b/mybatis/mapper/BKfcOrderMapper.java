package com.sample.test.kfc.b.mybatis.mapper;

import com.sample.test.kfc.b.mybatis.dto.BKfcOrder;
import java.util.List;
import org.apache.ibatis.annotations.Param;

public interface BKfcOrderMapper {

    List<BKfcOrder> findAll();

    BKfcOrder findById(@Param("id") Long id);

    int insert(BKfcOrder order);

    int update(BKfcOrder order);

    int deleteById(@Param("id") Long id);
}
