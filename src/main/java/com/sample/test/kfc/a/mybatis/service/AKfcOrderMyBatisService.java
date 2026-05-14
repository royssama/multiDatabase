package com.sample.test.kfc.a.mybatis.service;

import com.sample.test.kfc.a.mybatis.dto.AKfcOrder;
import com.sample.test.kfc.a.mybatis.mapper.AKfcOrderMapper;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;

@Service
@RequiredArgsConstructor
@Transactional(transactionManager = "aMyBatisTransactionManager", readOnly = true)
public class AKfcOrderMyBatisService {

    private final AKfcOrderMapper mapper;

    public List<AKfcOrder> findAll() {
        return mapper.findAll();
    }

    public AKfcOrder findById(Long id) {
        AKfcOrder order = mapper.findById(id);
        if (order == null) {
            throw new IllegalArgumentException("A module order not found. id=" + id);
        }
        return order;
    }

    @Transactional(transactionManager = "aMyBatisTransactionManager")
    public AKfcOrder create(String menuName, Integer quantity, String orderStatus) {
        AKfcOrder order = AKfcOrder.builder()
                .menuName(menuName)
                .quantity(quantity)
                .orderStatus(defaultStatus(orderStatus))
                .build();
        mapper.insert(order);
        return order;
    }

    @Transactional(transactionManager = "aMyBatisTransactionManager")
    public AKfcOrder update(Long id, String menuName, Integer quantity, String orderStatus) {
        AKfcOrder order = AKfcOrder.builder()
                .id(id)
                .menuName(menuName)
                .quantity(quantity)
                .orderStatus(defaultStatus(orderStatus))
                .build();
        if (mapper.update(order) == 0) {
            throw new IllegalArgumentException("A module order not found. id=" + id);
        }
        return findById(id);
    }

    @Transactional(transactionManager = "aMyBatisTransactionManager")
    public void delete(Long id) {
        if (mapper.deleteById(id) == 0) {
            throw new IllegalArgumentException("A module order not found. id=" + id);
        }
    }

    private String defaultStatus(String orderStatus) {
        return StringUtils.hasText(orderStatus) ? orderStatus : "READY";
    }
}
