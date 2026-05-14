package com.sample.test.kfc.a.tr.tra.service;

import com.sample.test.kfc.a.tr.tra.domain.ATraMenu;
import com.sample.test.kfc.a.tr.tra.dto.ATraOrder;
import com.sample.test.kfc.a.tr.tra.mapper.ATraOrderMapper;
import com.sample.test.kfc.a.tr.tra.repository.ATraMenuRepository;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;

@Service
@RequiredArgsConstructor
public class ATraServiceImpl implements ATraService {

    private final ATraMenuRepository menuRepository;
    private final ATraOrderMapper orderMapper;

    @Override
    @Transactional(transactionManager = "aTransactionManager", readOnly = true)
    public List<ATraMenu> findJpaMenus() {
        return menuRepository.findAll();
    }

    @Override
    @Transactional(transactionManager = "aTransactionManager", readOnly = true)
    public ATraMenu findJpaMenu(Long id) {
        return menuRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("A module menu not found. id=" + id));
    }

    @Override
    @Transactional(transactionManager = "aTransactionManager")
    public ATraMenu createJpaMenu(String menuName, Integer price, String description) {
        ATraMenu menu = ATraMenu.builder()
                .menuName(menuName)
                .price(price)
                .description(description)
                .build();
        return menuRepository.save(menu);
    }

    @Override
    @Transactional(transactionManager = "aTransactionManager")
    public ATraMenu updateJpaMenu(Long id, String menuName, Integer price, String description) {
        ATraMenu menu = findJpaMenu(id);
        menu.update(menuName, price, description);
        return menu;
    }

    @Override
    @Transactional(transactionManager = "aTransactionManager")
    public void deleteJpaMenu(Long id) {
        menuRepository.deleteById(id);
    }

    @Override
    @Transactional(transactionManager = "aMyBatisTransactionManager", readOnly = true)
    public List<ATraOrder> findMyBatisOrders() {
        return orderMapper.findAll();
    }

    @Override
    @Transactional(transactionManager = "aMyBatisTransactionManager", readOnly = true)
    public ATraOrder findMyBatisOrder(Long id) {
        ATraOrder order = orderMapper.findById(id);
        if (order == null) {
            throw new IllegalArgumentException("A module order not found. id=" + id);
        }
        return order;
    }

    @Override
    @Transactional(transactionManager = "aMyBatisTransactionManager")
    public ATraOrder createMyBatisOrder(String menuName, Integer quantity, String orderStatus) {
        ATraOrder order = ATraOrder.builder()
                .menuName(menuName)
                .quantity(quantity)
                .orderStatus(defaultStatus(orderStatus))
                .build();
        orderMapper.insert(order);
        return order;
    }

    @Override
    @Transactional(transactionManager = "aMyBatisTransactionManager")
    public ATraOrder updateMyBatisOrder(Long id, String menuName, Integer quantity, String orderStatus) {
        ATraOrder order = ATraOrder.builder()
                .id(id)
                .menuName(menuName)
                .quantity(quantity)
                .orderStatus(defaultStatus(orderStatus))
                .build();
        if (orderMapper.update(order) == 0) {
            throw new IllegalArgumentException("A module order not found. id=" + id);
        }
        return findMyBatisOrder(id);
    }

    @Override
    @Transactional(transactionManager = "aMyBatisTransactionManager")
    public void deleteMyBatisOrder(Long id) {
        if (orderMapper.deleteById(id) == 0) {
            throw new IllegalArgumentException("A module order not found. id=" + id);
        }
    }

    private String defaultStatus(String orderStatus) {
        return StringUtils.hasText(orderStatus) ? orderStatus : "READY";
    }
}
