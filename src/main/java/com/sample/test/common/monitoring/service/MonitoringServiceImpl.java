package com.sample.test.common.monitoring.service;

import com.sample.test.common.monitoring.domain.MonitoringMenu;
import com.sample.test.common.monitoring.dto.MonitoringOrder;
import com.sample.test.common.monitoring.mapper.MonitoringOrderMapper;
import com.sample.test.common.monitoring.repository.MonitoringMenuRepository;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;

@Service
@RequiredArgsConstructor
public class MonitoringServiceImpl implements MonitoringService {

    private final MonitoringMenuRepository menuRepository;
    private final MonitoringOrderMapper orderMapper;

    @Override
    @Transactional(transactionManager = "commonTransactionManager", readOnly = true)
    public List<MonitoringMenu> findJpaMenus() {
        return menuRepository.findAll();
    }

    @Override
    @Transactional(transactionManager = "commonTransactionManager", readOnly = true)
    public MonitoringMenu findJpaMenu(Long id) {
        return menuRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException(
                        "common 데이터소스(JPA)에서 메뉴를 찾을 수 없습니다. id=" + id));
    }

    @Override
    @Transactional(transactionManager = "commonTransactionManager")
    public MonitoringMenu createJpaMenu(String menuName, Integer price, String description) {
        MonitoringMenu menu = MonitoringMenu.builder()
                .menuName(menuName)
                .price(price)
                .description(description)
                .build();
        return menuRepository.save(menu);
    }

    @Override
    @Transactional(transactionManager = "commonTransactionManager")
    public MonitoringMenu updateJpaMenu(Long id, String menuName, Integer price, String description) {
        MonitoringMenu menu = findJpaMenu(id);
        menu.update(menuName, price, description);
        return menu;
    }

    @Override
    @Transactional(transactionManager = "commonTransactionManager")
    public void deleteJpaMenu(Long id) {
        menuRepository.deleteById(id);
    }

    @Override
    @Transactional(transactionManager = "commonMyBatisTransactionManager", readOnly = true)
    public List<MonitoringOrder> findMyBatisOrders() {
        return orderMapper.findAll();
    }

    @Override
    @Transactional(transactionManager = "commonMyBatisTransactionManager", readOnly = true)
    public MonitoringOrder findMyBatisOrder(Long id) {
        MonitoringOrder order = orderMapper.findById(id);
        if (order == null) {
            throw new IllegalArgumentException(
                    "common 데이터소스(MyBatis)에서 주문을 찾을 수 없습니다. id=" + id);
        }
        return order;
    }

    @Override
    @Transactional(transactionManager = "commonMyBatisTransactionManager")
    public MonitoringOrder createMyBatisOrder(String menuName, Integer quantity, String orderStatus) {
        MonitoringOrder order = MonitoringOrder.builder()
                .menuName(menuName)
                .quantity(quantity)
                .orderStatus(defaultStatus(orderStatus))
                .build();
        orderMapper.insert(order);
        return order;
    }

    @Override
    @Transactional(transactionManager = "commonMyBatisTransactionManager")
    public MonitoringOrder updateMyBatisOrder(Long id, String menuName, Integer quantity, String orderStatus) {
        MonitoringOrder order = MonitoringOrder.builder()
                .id(id)
                .menuName(menuName)
                .quantity(quantity)
                .orderStatus(defaultStatus(orderStatus))
                .build();
        if (orderMapper.update(order) == 0) {
            throw new IllegalArgumentException(
                    "common 데이터소스(MyBatis)에서 주문을 찾을 수 없습니다. id=" + id);
        }
        return findMyBatisOrder(id);
    }

    @Override
    @Transactional(transactionManager = "commonMyBatisTransactionManager")
    public void deleteMyBatisOrder(Long id) {
        if (orderMapper.deleteById(id) == 0) {
            throw new IllegalArgumentException(
                    "common 데이터소스(MyBatis)에서 주문을 찾을 수 없습니다. id=" + id);
        }
    }

    private String defaultStatus(String orderStatus) {
        return StringUtils.hasText(orderStatus) ? orderStatus : "READY";
    }
}
