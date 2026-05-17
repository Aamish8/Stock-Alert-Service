package com.aamish.stock_alert_service.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;

@Entity
@Data
public class StockAlert {
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
      private Long id;
      private String symbol;
      private double targetPrice;
      private String conditionType;
      private boolean triggered;
      private String email;
}
