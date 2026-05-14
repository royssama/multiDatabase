package com.sample.test.kfc.a.tr.tra.mapper;

import com.sample.test.kfc.a.tr.tra.dto.ATraOrder;
import java.util.List;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

@Mapper
public interface ATraOrderMapper {

    List<ATraOrder> findAll();

    ATraOrder findById(@Param("id") Long id);

    int insert(ATraOrder order);

    int update(ATraOrder order);

    int deleteById(@Param("id") Long id);
}
