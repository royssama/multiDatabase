package com.sample.test.common.monitoring.repository;

import com.sample.test.common.monitoring.domain.MonitoringMenu;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MonitoringMenuRepository extends JpaRepository<MonitoringMenu, Long> {
}
