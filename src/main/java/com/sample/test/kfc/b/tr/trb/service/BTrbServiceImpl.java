package com.sample.test.kfc.b.tr.trb.service;

import com.sample.test.kfc.b.tr.trb.domain.BTrbMenu;
import com.sample.test.kfc.b.tr.trb.dto.BTrbOrder;
import com.sample.test.kfc.b.tr.trb.mapper.BTrbOrderMapper;
import com.sample.test.kfc.b.tr.trb.repository.BTrbMenuRepository;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;

@Service
@RequiredArgsConstructor
public class BTrbServiceImpl implements BTrbService {

    private final BTrbMenuRepository menuRepository;
    private final BTrbOrderMapper orderMapper;

    @Override
    @Transactional(transactionManager = "bTransactionManager", readOnly = true)
    public List<BTrbMenu> findJpaMenus() {
        return menuRepository.findAll();
    }

    @Override
    @Transactional(transactionManager = "bTransactionManager", readOnly = true)
    public BTrbMenu findJpaMenu(Long id) {
        return menuRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("B module menu not found. id=" + id));
    }

    @Override
    @Transactional(transactionManager = "bTransactionManager")
    public BTrbMenu createJpaMenu(String menuName, Integer price, String description) {
        BTrbMenu menu = BTrbMenu.builder()
                .menuName(menuName)
                .price(price)
                .description(description)
                .build();
        return menuRepository.save(menu);
    }

    @Override
    @Transactional(transactionManager = "bTransactionManager")
    public BTrbMenu updateJpaMenu(Long id, String menuName, Integer price, String description) {
        BTrbMenu menu = findJpaMenu(id);
        menu.update(menuName, price, description);
        return menu;
    }

    @Override
    @Transactional(transactionManager = "bTransactionManager")
    public void deleteJpaMenu(Long id) {
        menuRepository.deleteById(id);
    }

    @Override
    @Transactional(transactionManager = "bMyBatisTransactionManager", readOnly = true)
    public List<BTrbOrder> findMyBatisOrders() {
        return orderMapper.findAll();
    }

    @Override
    @Transactional(transactionManager = "bMyBatisTransactionManager", readOnly = true)
    public BTrbOrder findMyBatisOrder(Long id) {
        BTrbOrder order = orderMapper.findById(id);
        if (order == null) {
            throw new IllegalArgumentException("B module order not found. id=" + id);
        }
        return order;
    }

    @Override
    @Transactional(transactionManager = "bMyBatisTransactionManager")
    public BTrbOrder createMyBatisOrder(String menuName, Integer quantity, String orderStatus) {
        BTrbOrder order = BTrbOrder.builder()
                .menuName(menuName)
                .quantity(quantity)
                .orderStatus(defaultStatus(orderStatus))
                .build();
        orderMapper.insert(order);
        return order;
    }

    @Override
    @Transactional(transactionManager = "bMyBatisTransactionManager")
    public BTrbOrder updateMyBatisOrder(Long id, String menuName, Integer quantity, String orderStatus) {
        BTrbOrder order = BTrbOrder.builder()
                .id(id)
                .menuName(menuName)
                .quantity(quantity)
                .orderStatus(defaultStatus(orderStatus))
                .build();
        if (orderMapper.update(order) == 0) {
            throw new IllegalArgumentException("B module order not found. id=" + id);
        }
        return findMyBatisOrder(id);
    }

    @Override
    @Transactional(transactionManager = "bMyBatisTransactionManager")
    public void deleteMyBatisOrder(Long id) {
        if (orderMapper.deleteById(id) == 0) {
            throw new IllegalArgumentException("B module order not found. id=" + id);
        }
    }

    private String defaultStatus(String orderStatus) {
        return StringUtils.hasText(orderStatus) ? orderStatus : "READY";
    }
}
