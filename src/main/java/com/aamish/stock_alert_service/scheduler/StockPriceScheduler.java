package com.aamish.stock_alert_service.scheduler;
import java.util.List;
import java.util.Random;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import com.aamish.stock_alert_service.entity.StockAlert;
import com.aamish.stock_alert_service.service.EmailService;
import com.aamish.stock_alert_service.service.StockAlertService;
import com.aamish.stock_alert_service.service.StockPriceService;

@Component
public class StockPriceScheduler {
   @Autowired 
   private StockAlertService service;
   @Autowired 
   private StockPriceService Pservice;
   @Autowired
   private EmailService mailService;
   @Scheduled(fixedRate=30000)
   public void checkAlerts() {
	   List<StockAlert>alerts=service.getPendingAlerts();
	   for(StockAlert alert:alerts) {
		   double currentPrice=Pservice.getCurrentPrice(alert.getSymbol());
		  boolean shouldTrigger=false;
		  System.out.println("Checking->"+alert.getSymbol()+" |Target "+alert.getTargetPrice()
		  +" |Current price "+currentPrice);
		  if(alert.getConditionType().equalsIgnoreCase("ABOVE")) {
			  shouldTrigger=currentPrice>alert.getTargetPrice();
		  }
		  else {
			  shouldTrigger=currentPrice<alert.getTargetPrice();
		  }
		  if(shouldTrigger) {
			  System.out.println("Alert Triggered-> "+"Symbol: "+alert.getSymbol()
			  +",Target: "+alert.getTargetPrice()+",Current price "+currentPrice);
			  alert.setTriggered(true);
			  mailService.sendAlertMail(alert.getEmail(),
					  alert.getSymbol(), currentPrice,alert.getTargetPrice(),alert.getConditionType());
			  service.save(alert);
		  }
	   }
	   
   }
   
}
