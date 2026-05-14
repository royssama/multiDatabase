package com.sample.test.kfc.d.tr.tra.api;

import com.sample.test.kfc.d.tr.tra.domain.DTraMenu;
import com.sample.test.kfc.d.tr.tra.dto.DTraMenuRequest;
import com.sample.test.kfc.d.tr.tra.dto.DTraOrder;
import com.sample.test.kfc.d.tr.tra.dto.DTraOrderRequest;
import com.sample.test.kfc.d.tr.tra.service.DTraService;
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
@RequestMapping("/api/d/tr/tra")
public class DTraController {

    private final DTraService service;

    @GetMapping("/jpa/menus")
    public List<DTraMenu> findJpaMenus() {
        return service.findJpaMenus();
    }

    @GetMapping("/jpa/menus/{id}")
    public DTraMenu findJpaMenu(@PathVariable Long id) {
        return service.findJpaMenu(id);
    }

    @PostMapping("/jpa/menus")
    @ResponseStatus(HttpStatus.CREATED)
    public DTraMenu createJpaMenu(@RequestBody DTraMenuRequest request) {
        return service.createJpaMenu(request.getMenuName(), request.getPrice(), request.getDescription());
    }

    @PutMapping("/jpa/menus/{id}")
    public DTraMenu updateJpaMenu(@PathVariable Long id, @RequestBody DTraMenuRequest request) {
        return service.updateJpaMenu(id, request.getMenuName(), request.getPrice(), request.getDescription());
    }

    @DeleteMapping("/jpa/menus/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteJpaMenu(@PathVariable Long id) {
        service.deleteJpaMenu(id);
    }

    @GetMapping("/mybatis/orders")
    public List<DTraOrder> findMyBatisOrders() {
        return service.findMyBatisOrders();
    }

    @GetMapping("/mybatis/orders/{id}")
    public DTraOrder findMyBatisOrder(@PathVariable Long id) {
        return service.findMyBatisOrder(id);
    }

    @PostMapping("/mybatis/orders")
    @ResponseStatus(HttpStatus.CREATED)
    public DTraOrder createMyBatisOrder(@RequestBody DTraOrderRequest request) {
        return service.createMyBatisOrder(request.getMenuName(), request.getQuantity(), request.getOrderStatus());
    }

    @PutMapping("/mybatis/orders/{id}")
    public DTraOrder updateMyBatisOrder(@PathVariable Long id, @RequestBody DTraOrderRequest request) {
        return service.updateMyBatisOrder(id, request.getMenuName(), request.getQuantity(), request.getOrderStatus());
    }

    @DeleteMapping("/mybatis/orders/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteMyBatisOrder(@PathVariable Long id) {
        service.deleteMyBatisOrder(id);
    }
}
