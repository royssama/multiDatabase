package com.sample.test.kfc.b.mybatis.service;

import com.sample.test.kfc.b.mybatis.dto.BKfcOrder;
import com.sample.test.kfc.b.mybatis.mapper.BKfcOrderMapper;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;

@Service
@RequiredArgsConstructor
@Transactional(transactionManager = "bMyBatisTransactionManager", readOnly = true)
public class BKfcOrderMyBatisService {

    private final BKfcOrderMapper mapper;

    public List<BKfcOrder> findAll() {
        return mapper.findAll();
    }

    public BKfcOrder findById(Long id) {
        BKfcOrder order = mapper.findById(id);
        if (order == null) {
            throw new IllegalArgumentException("B module order not found. id=" + id);
        }
        return order;
    }

    @Transactional(transactionManager = "bMyBatisTransactionManager")
    public BKfcOrder create(String menuName, Integer quantity, String orderStatus) {
        BKfcOrder order = BKfcOrder.builder()
                .menuName(menuName)
                .quantity(quantity)
                .orderStatus(defaultStatus(orderStatus))
                .build();
        mapper.insert(order);
        return order;
    }

    @Transactional(transactionManager = "bMyBatisTransactionManager")
    public BKfcOrder update(Long id, String menuName, Integer quantity, String orderStatus) {
        BKfcOrder order = BKfcOrder.builder()
                .id(id)
                .menuName(menuName)
                .quantity(quantity)
                .orderStatus(defaultStatus(orderStatus))
                .build();
        if (mapper.update(order) == 0) {
            throw new IllegalArgumentException("B module order not found. id=" + id);
        }
        return findById(id);
    }

    @Transactional(transactionManager = "bMyBatisTransactionManager")
    public void delete(Long id) {
        if (mapper.deleteById(id) == 0) {
            throw new IllegalArgumentException("B module order not found. id=" + id);
        }
    }

    private String defaultStatus(String orderStatus) {
        return StringUtils.hasText(orderStatus) ? orderStatus : "READY";
    }
}
