package com.sample.test.kfc.b.tr.trb.service;

import com.sample.test.kfc.b.tr.trb.domain.BTrbMenu;
import com.sample.test.kfc.b.tr.trb.dto.BTrbOrder;
import java.util.List;

public interface BTrbService {

    List<BTrbMenu> findJpaMenus();

    BTrbMenu findJpaMenu(Long id);

    BTrbMenu createJpaMenu(String menuName, Integer price, String description);

    BTrbMenu updateJpaMenu(Long id, String menuName, Integer price, String description);

    void deleteJpaMenu(Long id);

    List<BTrbOrder> findMyBatisOrders();

    BTrbOrder findMyBatisOrder(Long id);

    BTrbOrder createMyBatisOrder(String menuName, Integer quantity, String orderStatus);

    BTrbOrder updateMyBatisOrder(Long id, String menuName, Integer quantity, String orderStatus);

    void deleteMyBatisOrder(Long id);
}
