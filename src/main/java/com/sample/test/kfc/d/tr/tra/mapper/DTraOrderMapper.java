package com.sample.test.kfc.d.tr.tra.mapper;

import com.sample.test.kfc.d.tr.tra.dto.DTraOrder;
import java.util.List;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

@Mapper
public interface DTraOrderMapper {

    List<DTraOrder> findAll();

    DTraOrder findById(@Param("id") Long id);

    int insert(DTraOrder order);

    int update(DTraOrder order);

    int deleteById(@Param("id") Long id);
}
