package com.sample.test.kfc.a.tr.tra.api;

import com.sample.test.kfc.a.tr.tra.domain.ATraMenu;
import com.sample.test.kfc.a.tr.tra.dto.ATraMenuRequest;
import com.sample.test.kfc.a.tr.tra.dto.ATraOrder;
import com.sample.test.kfc.a.tr.tra.dto.ATraOrderRequest;
import com.sample.test.kfc.a.tr.tra.service.ATraService;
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
@RequestMapping("/api/a/tr/tra")
public class ATraController {

    private final ATraService service;

    @GetMapping("/jpa/menus")
    public List<ATraMenu> findJpaMenus() {
        return service.findJpaMenus();
    }

    @GetMapping("/jpa/menus/{id}")
    public ATraMenu findJpaMenu(@PathVariable Long id) {
        return service.findJpaMenu(id);
    }

    @PostMapping("/jpa/menus")
    @ResponseStatus(HttpStatus.CREATED)
    public ATraMenu createJpaMenu(@RequestBody ATraMenuRequest request) {
        return service.createJpaMenu(request.getMenuName(), request.getPrice(), request.getDescription());
    }

    @PutMapping("/jpa/menus/{id}")
    public ATraMenu updateJpaMenu(@PathVariable Long id, @RequestBody ATraMenuRequest request) {
        return service.updateJpaMenu(id, request.getMenuName(), request.getPrice(), request.getDescription());
    }

    @DeleteMapping("/jpa/menus/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteJpaMenu(@PathVariable Long id) {
        service.deleteJpaMenu(id);
    }

    @GetMapping("/mybatis/orders")
    public List<ATraOrder> findMyBatisOrders() {
        return service.findMyBatisOrders();
    }

    @GetMapping("/mybatis/orders/{id}")
    public ATraOrder findMyBatisOrder(@PathVariable Long id) {
        return service.findMyBatisOrder(id);
    }

    @PostMapping("/mybatis/orders")
    @ResponseStatus(HttpStatus.CREATED)
    public ATraOrder createMyBatisOrder(@RequestBody ATraOrderRequest request) {
        return service.createMyBatisOrder(request.getMenuName(), request.getQuantity(), request.getOrderStatus());
    }

    @PutMapping("/mybatis/orders/{id}")
    public ATraOrder updateMyBatisOrder(@PathVariable Long id, @RequestBody ATraOrderRequest request) {
        return service.updateMyBatisOrder(id, request.getMenuName(), request.getQuantity(), request.getOrderStatus());
    }

    @DeleteMapping("/mybatis/orders/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteMyBatisOrder(@PathVariable Long id) {
        service.deleteMyBatisOrder(id);
    }
}
