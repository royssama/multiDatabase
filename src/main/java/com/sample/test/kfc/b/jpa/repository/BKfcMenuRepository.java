package com.sample.test.kfc.b.jpa.repository;

import com.sample.test.kfc.b.jpa.entity.BKfcMenu;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BKfcMenuRepository extends JpaRepository<BKfcMenu, Long> {
}
