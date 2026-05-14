package com.sample.test.common.monitoring.api;

import com.sample.test.common.monitoring.domain.MonitoringMenu;
import com.sample.test.common.monitoring.dto.MonitoringMenuRequest;
import com.sample.test.common.monitoring.dto.MonitoringOrder;
import com.sample.test.common.monitoring.dto.MonitoringOrderRequest;
import com.sample.test.common.monitoring.service.MonitoringService;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/common/monitoring")
public class MonitoringController {

    private final MonitoringService monitoringService;

    @GetMapping("/jpa/menus")
    public List<MonitoringMenu> findJpaMenus() {
        return monitoringService.findJpaMenus();
    }

    @GetMapping("/jpa/menus/{id}")
    public MonitoringMenu findJpaMenu(@PathVariable Long id) {
        return monitoringService.findJpaMenu(id);
    }

    @PostMapping("/jpa/menus")
    @ResponseStatus(HttpStatus.CREATED)
    public MonitoringMenu createJpaMenu(@RequestBody MonitoringMenuRequest request) {
        return monitoringService.createJpaMenu(
                request.getMenuName(), request.getPrice(), request.getDescription());
    }

    @PutMapping("/jpa/menus/{id}")
    public MonitoringMenu updateJpaMenu(@PathVariable Long id, @RequestBody MonitoringMenuRequest request) {
        return monitoringService.updateJpaMenu(
                id, request.getMenuName(), request.getPrice(), request.getDescription());
    }

    @DeleteMapping("/jpa/menus/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteJpaMenu(@PathVariable Long id) {
        monitoringService.deleteJpaMenu(id);
    }

    @GetMapping("/mybatis/orders")
    public List<MonitoringOrder> findMyBatisOrders() {
        return monitoringService.findMyBatisOrders();
    }

    @GetMapping("/mybatis/orders/{id}")
    public MonitoringOrder findMyBatisOrder(@PathVariable Long id) {
        return monitoringService.findMyBatisOrder(id);
    }

    @PostMapping("/mybatis/orders")
    @ResponseStatus(HttpStatus.CREATED)
    public MonitoringOrder createMyBatisOrder(@RequestBody MonitoringOrderRequest request) {
        return monitoringService.createMyBatisOrder(
                request.getMenuName(), request.getQuantity(), request.getOrderStatus());
    }

    @PutMapping("/mybatis/orders/{id}")
    public MonitoringOrder updateMyBatisOrder(@PathVariable Long id, @RequestBody MonitoringOrderRequest request) {
        return monitoringService.updateMyBatisOrder(
                id, request.getMenuName(), request.getQuantity(), request.getOrderStatus());
    }

    @DeleteMapping("/mybatis/orders/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteMyBatisOrder(@PathVariable Long id) {
        monitoringService.deleteMyBatisOrder(id);
    }
}
