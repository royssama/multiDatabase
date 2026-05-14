package com.sample.test.kfc.b.tr.trb.api;

import com.sample.test.kfc.b.tr.trb.domain.BTrbMenu;
import com.sample.test.kfc.b.tr.trb.dto.BTrbMenuRequest;
import com.sample.test.kfc.b.tr.trb.dto.BTrbOrder;
import com.sample.test.kfc.b.tr.trb.dto.BTrbOrderRequest;
import com.sample.test.kfc.b.tr.trb.service.BTrbService;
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
@RequestMapping("/api/b/tr/trb")
public class BTrbController {

    private final BTrbService service;

    @GetMapping("/jpa/menus")
    public List<BTrbMenu> findJpaMenus() {
        return service.findJpaMenus();
    }

    @GetMapping("/jpa/menus/{id}")
    public BTrbMenu findJpaMenu(@PathVariable Long id) {
        return service.findJpaMenu(id);
    }

    @PostMapping("/jpa/menus")
    @ResponseStatus(HttpStatus.CREATED)
    public BTrbMenu createJpaMenu(@RequestBody BTrbMenuRequest request) {
        return service.createJpaMenu(request.getMenuName(), request.getPrice(), request.getDescription());
    }

    @PutMapping("/jpa/menus/{id}")
    public BTrbMenu updateJpaMenu(@PathVariable Long id, @RequestBody BTrbMenuRequest request) {
        return service.updateJpaMenu(id, request.getMenuName(), request.getPrice(), request.getDescription());
    }

    @DeleteMapping("/jpa/menus/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteJpaMenu(@PathVariable Long id) {
        service.deleteJpaMenu(id);
    }

    @GetMapping("/mybatis/orders")
    public List<BTrbOrder> findMyBatisOrders() {
        return service.findMyBatisOrders();
    }

    @GetMapping("/mybatis/orders/{id}")
    public BTrbOrder findMyBatisOrder(@PathVariable Long id) {
        return service.findMyBatisOrder(id);
    }

    @PostMapping("/mybatis/orders")
    @ResponseStatus(HttpStatus.CREATED)
    public BTrbOrder createMyBatisOrder(@RequestBody BTrbOrderRequest request) {
        return service.createMyBatisOrder(request.getMenuName(), request.getQuantity(), request.getOrderStatus());
    }

    @PutMapping("/mybatis/orders/{id}")
    public BTrbOrder updateMyBatisOrder(@PathVariable Long id, @RequestBody BTrbOrderRequest request) {
        return service.updateMyBatisOrder(id, request.getMenuName(), request.getQuantity(), request.getOrderStatus());
    }

    @DeleteMapping("/mybatis/orders/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteMyBatisOrder(@PathVariable Long id) {
        service.deleteMyBatisOrder(id);
    }
}
