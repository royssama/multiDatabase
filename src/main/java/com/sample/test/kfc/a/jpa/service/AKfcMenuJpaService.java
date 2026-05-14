package com.sample.test.kfc.a.jpa.service;

import com.sample.test.kfc.a.jpa.entity.AKfcMenu;
import com.sample.test.kfc.a.jpa.repository.AKfcMenuRepository;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional(transactionManager = "aTransactionManager", readOnly = true)
public class AKfcMenuJpaService {

    private final AKfcMenuRepository repository;

    public List<AKfcMenu> findAll() {
        return repository.findAll();
    }

    public AKfcMenu findById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("A module menu not found. id=" + id));
    }

    @Transactional(transactionManager = "aTransactionManager")
    public AKfcMenu create(String menuName, Integer price, String description) {
        AKfcMenu menu = AKfcMenu.builder()
                .menuName(menuName)
                .price(price)
                .description(description)
                .build();
        return repository.save(menu);
    }

    @Transactional(transactionManager = "aTransactionManager")
    public AKfcMenu update(Long id, String menuName, Integer price, String description) {
        AKfcMenu menu = findById(id);
        menu.update(menuName, price, description);
        return menu;
    }

    @Transactional(transactionManager = "aTransactionManager")
    public void delete(Long id) {
        repository.deleteById(id);
    }
}
