package com.sample.test.kfc.r.tr.trb.service;

import com.sample.test.kfc.r.tr.trb.domain.RTrbMenu;
import com.sample.test.kfc.r.tr.trb.dto.RTrbOrder;
import com.sample.test.kfc.r.tr.trb.mapper.RTrbOrderMapper;
import com.sample.test.kfc.r.tr.trb.repository.RTrbMenuRepository;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;

@Service
@RequiredArgsConstructor
public class RTrbServiceImpl implements RTrbService {

    private final RTrbMenuRepository menuRepository;
    private final RTrbOrderMapper orderMapper;

    @Override
    @Transactional(transactionManager = "rTransactionManager", readOnly = true)
    public List<RTrbMenu> findJpaMenus() {
        return menuRepository.findAll();
    }

    @Override
    @Transactional(transactionManager = "rTransactionManager", readOnly = true)
    public RTrbMenu findJpaMenu(Long id) {
        return menuRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("r 데이터소스(JPA)에서 메뉴를 찾을 수 없습니다. id=" + id));
    }

    @Override
    @Transactional(transactionManager = "rTransactionManager")
    public RTrbMenu createJpaMenu(String menuName, Integer price, String description) {
        RTrbMenu menu = RTrbMenu.builder()
                .menuName(menuName)
                .price(price)
                .description(description)
                .build();
        return menuRepository.save(menu);
    }

    @Override
    @Transactional(transactionManager = "rTransactionManager")
    public RTrbMenu updateJpaMenu(Long id, String menuName, Integer price, String description) {
        RTrbMenu menu = findJpaMenu(id);
        menu.update(menuName, price, description);
        return menu;
    }

    @Override
    @Transactional(transactionManager = "rTransactionManager")
    public void deleteJpaMenu(Long id) {
        menuRepository.deleteById(id);
    }

    @Override
    @Transactional(transactionManager = "rMyBatisTransactionManager", readOnly = true)
    public List<RTrbOrder> findMyBatisOrders() {
        return orderMapper.findAll();
    }

    @Override
    @Transactional(transactionManager = "rMyBatisTransactionManager", readOnly = true)
    public RTrbOrder findMyBatisOrder(Long id) {
        RTrbOrder order = orderMapper.findById(id);
        if (order == null) {
            throw new IllegalArgumentException(
                    "r 데이터소스(MyBatis)에서 주문을 찾을 수 없습니다. id=" + id
                            + ". d·r가 서로 다른 DB 사용자이면 ORDER_ID는 스키마마다 별개입니다.");
        }
        return order;
    }

    @Override
    @Transactional(transactionManager = "rMyBatisTransactionManager")
    public RTrbOrder createMyBatisOrder(String menuName, Integer quantity, String orderStatus) {
        RTrbOrder order = RTrbOrder.builder()
                .menuName(menuName)
                .quantity(quantity)
                .orderStatus(defaultStatus(orderStatus))
                .build();
        orderMapper.insert(order);
        return order;
    }

    @Override
    @Transactional(transactionManager = "rMyBatisTransactionManager")
    public RTrbOrder updateMyBatisOrder(Long id, String menuName, Integer quantity, String orderStatus) {
        RTrbOrder order = RTrbOrder.builder()
                .id(id)
                .menuName(menuName)
                .quantity(quantity)
                .orderStatus(defaultStatus(orderStatus))
                .build();
        if (orderMapper.update(order) == 0) {
            throw new IllegalArgumentException(
                    "r 데이터소스(MyBatis)에서 주문을 찾을 수 없습니다. id=" + id
                            + ". d·r가 서로 다른 DB 사용자이면 ORDER_ID는 스키마마다 별개입니다.");
        }
        return findMyBatisOrder(id);
    }

    @Override
    @Transactional(transactionManager = "rMyBatisTransactionManager")
    public void deleteMyBatisOrder(Long id) {
        if (orderMapper.deleteById(id) == 0) {
            throw new IllegalArgumentException(
                    "r 데이터소스(MyBatis)에서 주문을 찾을 수 없습니다. id=" + id
                            + ". d·r가 서로 다른 DB 사용자이면 ORDER_ID는 스키마마다 별개입니다.");
        }
    }

    private String defaultStatus(String orderStatus) {
        return StringUtils.hasText(orderStatus) ? orderStatus : "READY";
    }
}
