package com.sample.test.kfc.b.jpa.controller;

import com.sample.test.kfc.b.jpa.entity.BKfcMenu;
import com.sample.test.kfc.b.jpa.service.BKfcMenuJpaService;
import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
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
@RequestMapping("/api/b/jpa/menus")
public class BKfcMenuJpaController {

    private final BKfcMenuJpaService service;

    @GetMapping
    public List<BKfcMenu> findAll() {
        return service.findAll();
    }

    @GetMapping("/{id}")
    public BKfcMenu findById(@PathVariable Long id) {
        return service.findById(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public BKfcMenu create(@RequestBody MenuRequest request) {
        return service.create(request.getMenuName(), request.getPrice(), request.getDescription());
    }

    @PutMapping("/{id}")
    public BKfcMenu update(@PathVariable Long id, @RequestBody MenuRequest request) {
        return service.update(id, request.getMenuName(), request.getPrice(), request.getDescription());
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }

    @Getter
    @Setter
    @NoArgsConstructor
    @AllArgsConstructor
    public static class MenuRequest {
        private String menuName;
        private Integer price;
        private String description;
    }
}
