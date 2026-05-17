package com.aamish.stock_alert_service.controller;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.aamish.stock_alert_service.entity.StockAlert;
import com.aamish.stock_alert_service.service.StockAlertService;

@RestController
@RequestMapping("/api/alert")
public class StockAlertController {
    @Autowired
   private StockAlertService service;
    @PostMapping
    public StockAlert createAlert(@RequestBody StockAlert alert) {
    	return service.createAlert(alert);
    }
    @GetMapping("/getById/{id}")
    public StockAlert getById(@PathVariable long id) {
    	return service.getById(id);
    }
    @GetMapping("/getAllAlerts")
    public List<StockAlert> getAll(){
    	return service.getAll();
    }
    @PutMapping("/update/{id}")
	public StockAlert updateAlert(@PathVariable long id,@RequestBody StockAlert alert) {
		return service.updateAlert(id,alert);
	}
    @DeleteMapping("/deleteById/{id}")
    public ResponseEntity<?> deleteAlertById(@PathVariable long id) {
    	service.deleteAlertById(id);
    	return new ResponseEntity<>(HttpStatus.OK);
    }
}
