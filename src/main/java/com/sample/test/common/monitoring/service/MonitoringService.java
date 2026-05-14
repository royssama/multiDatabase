package com.sample.test.common.monitoring.service;

import com.sample.test.common.monitoring.domain.MonitoringMenu;
import com.sample.test.common.monitoring.dto.MonitoringOrder;
import java.util.List;

public interface MonitoringService {

    List<MonitoringMenu> findJpaMenus();

    MonitoringMenu findJpaMenu(Long id);

    MonitoringMenu createJpaMenu(String menuName, Integer price, String description);

    MonitoringMenu updateJpaMenu(Long id, String menuName, Integer price, String description);

    void deleteJpaMenu(Long id);

    List<MonitoringOrder> findMyBatisOrders();

    MonitoringOrder findMyBatisOrder(Long id);

    MonitoringOrder createMyBatisOrder(String menuName, Integer quantity, String orderStatus);

    MonitoringOrder updateMyBatisOrder(Long id, String menuName, Integer quantity, String orderStatus);

    void deleteMyBatisOrder(Long id);
}
