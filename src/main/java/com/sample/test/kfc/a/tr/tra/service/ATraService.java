package com.sample.test.kfc.a.tr.tra.service;

import com.sample.test.kfc.a.tr.tra.domain.ATraMenu;
import com.sample.test.kfc.a.tr.tra.dto.ATraOrder;
import java.util.List;

public interface ATraService {

    List<ATraMenu> findJpaMenus();

    ATraMenu findJpaMenu(Long id);

    ATraMenu createJpaMenu(String menuName, Integer price, String description);

    ATraMenu updateJpaMenu(Long id, String menuName, Integer price, String description);

    void deleteJpaMenu(Long id);

    List<ATraOrder> findMyBatisOrders();

    ATraOrder findMyBatisOrder(Long id);

    ATraOrder createMyBatisOrder(String menuName, Integer quantity, String orderStatus);

    ATraOrder updateMyBatisOrder(Long id, String menuName, Integer quantity, String orderStatus);

    void deleteMyBatisOrder(Long id);
}
