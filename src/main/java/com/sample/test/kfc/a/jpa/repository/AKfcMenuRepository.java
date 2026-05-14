package com.sample.test.kfc.a.jpa.repository;

import com.sample.test.kfc.a.jpa.entity.AKfcMenu;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AKfcMenuRepository extends JpaRepository<AKfcMenu, Long> {
}
