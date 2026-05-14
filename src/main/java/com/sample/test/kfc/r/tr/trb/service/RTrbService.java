package com.sample.test.kfc.r.tr.trb.service;

import com.sample.test.kfc.r.tr.trb.domain.RTrbMenu;
import com.sample.test.kfc.r.tr.trb.dto.RTrbOrder;
import java.util.List;

public interface RTrbService {

    List<RTrbMenu> findJpaMenus();

    RTrbMenu findJpaMenu(Long id);

    RTrbMenu createJpaMenu(String menuName, Integer price, String description);

    RTrbMenu updateJpaMenu(Long id, String menuName, Integer price, String description);

    void deleteJpaMenu(Long id);

    List<RTrbOrder> findMyBatisOrders();

    RTrbOrder findMyBatisOrder(Long id);

    RTrbOrder createMyBatisOrder(String menuName, Integer quantity, String orderStatus);

    RTrbOrder updateMyBatisOrder(Long id, String menuName, Integer quantity, String orderStatus);

    void deleteMyBatisOrder(Long id);
}
