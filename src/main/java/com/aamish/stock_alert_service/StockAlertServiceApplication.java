package com.aamish.stock_alert_service;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;
@EnableScheduling
@SpringBootApplication
public class StockAlertServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(StockAlertServiceApplication.class, args);
	}

}
