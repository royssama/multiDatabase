package com.sample.test.kfc.d.tr.tra.service;

import com.sample.test.kfc.d.tr.tra.domain.DTraMenu;
import com.sample.test.kfc.d.tr.tra.dto.DTraOrder;
import com.sample.test.kfc.d.tr.tra.mapper.DTraOrderMapper;
import com.sample.test.kfc.d.tr.tra.repository.DTraMenuRepository;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;

@Service
@RequiredArgsConstructor
public class DTraServiceImpl implements DTraService {

    private final DTraMenuRepository menuRepository;
    private final DTraOrderMapper orderMapper;

    @Override
    @Transactional(transactionManager = "dTransactionManager", readOnly = true)
    public List<DTraMenu> findJpaMenus() {
        return menuRepository.findAll();
    }

    @Override
    @Transactional(transactionManager = "dTransactionManager", readOnly = true)
    public DTraMenu findJpaMenu(Long id) {
        return menuRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("d 데이터소스(JPA)에서 메뉴를 찾을 수 없습니다. id=" + id));
    }

    @Override
    @Transactional(transactionManager = "dTransactionManager")
    public DTraMenu createJpaMenu(String menuName, Integer price, String description) {
        DTraMenu menu = DTraMenu.builder()
                .menuName(menuName)
                .price(price)
                .description(description)
                .build();
        return menuRepository.save(menu);
    }

    @Override
    @Transactional(transactionManager = "dTransactionManager")
    public DTraMenu updateJpaMenu(Long id, String menuName, Integer price, String description) {
        DTraMenu menu = findJpaMenu(id);
        menu.update(menuName, price, description);
        return menu;
    }

    @Override
    @Transactional(transactionManager = "dTransactionManager")
    public void deleteJpaMenu(Long id) {
        menuRepository.deleteById(id);
    }

    @Override
    @Transactional(transactionManager = "dMyBatisTransactionManager", readOnly = true)
    public List<DTraOrder> findMyBatisOrders() {
        return orderMapper.findAll();
    }

    @Override
    @Transactional(transactionManager = "dMyBatisTransactionManager", readOnly = true)
    public DTraOrder findMyBatisOrder(Long id) {
        DTraOrder order = orderMapper.findById(id);
        if (order == null) {
            throw new IllegalArgumentException(
                    "d 데이터소스(MyBatis)에서 주문을 찾을 수 없습니다. id=" + id
                            + ". d·r가 서로 다른 DB 사용자이면 ORDER_ID는 스키마마다 별개입니다.");
        }
        return order;
    }

    @Override
    @Transactional(transactionManager = "dMyBatisTransactionManager")
    public DTraOrder createMyBatisOrder(String menuName, Integer quantity, String orderStatus) {
        DTraOrder order = DTraOrder.builder()
                .menuName(menuName)
                .quantity(quantity)
                .orderStatus(defaultStatus(orderStatus))
                .build();
        orderMapper.insert(order);
        return order;
    }

    @Override
    @Transactional(transactionManager = "dMyBatisTransactionManager")
    public DTraOrder updateMyBatisOrder(Long id, String menuName, Integer quantity, String orderStatus) {
        DTraOrder order = DTraOrder.builder()
                .id(id)
                .menuName(menuName)
                .quantity(quantity)
                .orderStatus(defaultStatus(orderStatus))
                .build();
        if (orderMapper.update(order) == 0) {
            throw new IllegalArgumentException(
                    "d 데이터소스(MyBatis)에서 주문을 찾을 수 없습니다. id=" + id
                            + ". d·r가 서로 다른 DB 사용자이면 ORDER_ID는 스키마마다 별개입니다.");
        }
        return findMyBatisOrder(id);
    }

    @Override
    @Transactional(transactionManager = "dMyBatisTransactionManager")
    public void deleteMyBatisOrder(Long id) {
        if (orderMapper.deleteById(id) == 0) {
            throw new IllegalArgumentException(
                    "d 데이터소스(MyBatis)에서 주문을 찾을 수 없습니다. id=" + id
                            + ". d·r가 서로 다른 DB 사용자이면 ORDER_ID는 스키마마다 별개입니다.");
        }
    }

    private String defaultStatus(String orderStatus) {
        return StringUtils.hasText(orderStatus) ? orderStatus : "READY";
    }
}
