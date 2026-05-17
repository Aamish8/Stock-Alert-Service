package com.aamish.stock_alert_service.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.aamish.stock_alert_service.entity.StockAlert;

@Repository
public interface StockAlertRepository extends JpaRepository<StockAlert,Long> {

	List<StockAlert> findByTriggeredFalse();

}
