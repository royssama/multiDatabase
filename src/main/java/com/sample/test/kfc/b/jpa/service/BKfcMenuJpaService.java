package com.sample.test.kfc.b.jpa.service;

import com.sample.test.kfc.b.jpa.entity.BKfcMenu;
import com.sample.test.kfc.b.jpa.repository.BKfcMenuRepository;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional(transactionManager = "bTransactionManager", readOnly = true)
public class BKfcMenuJpaService {

    private final BKfcMenuRepository repository;

    public List<BKfcMenu> findAll() {
        return repository.findAll();
    }

    public BKfcMenu findById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("B module menu not found. id=" + id));
    }

    @Transactional(transactionManager = "bTransactionManager")
    public BKfcMenu create(String menuName, Integer price, String description) {
        BKfcMenu menu = BKfcMenu.builder()
                .menuName(menuName)
                .price(price)
                .description(description)
                .build();
        return repository.save(menu);
    }

    @Transactional(transactionManager = "bTransactionManager")
    public BKfcMenu update(Long id, String menuName, Integer price, String description) {
        BKfcMenu menu = findById(id);
        menu.update(menuName, price, description);
        return menu;
    }

    @Transactional(transactionManager = "bTransactionManager")
    public void delete(Long id) {
        repository.deleteById(id);
    }
}
