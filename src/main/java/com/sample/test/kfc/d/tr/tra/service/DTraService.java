package com.sample.test.kfc.d.tr.tra.service;

import com.sample.test.kfc.d.tr.tra.domain.DTraMenu;
import com.sample.test.kfc.d.tr.tra.dto.DTraOrder;
import java.util.List;

public interface DTraService {

    List<DTraMenu> findJpaMenus();

    DTraMenu findJpaMenu(Long id);

    DTraMenu createJpaMenu(String menuName, Integer price, String description);

    DTraMenu updateJpaMenu(Long id, String menuName, Integer price, String description);

    void deleteJpaMenu(Long id);

    List<DTraOrder> findMyBatisOrders();

    DTraOrder findMyBatisOrder(Long id);

    DTraOrder createMyBatisOrder(String menuName, Integer quantity, String orderStatus);

    DTraOrder updateMyBatisOrder(Long id, String menuName, Integer quantity, String orderStatus);

    void deleteMyBatisOrder(Long id);
}
