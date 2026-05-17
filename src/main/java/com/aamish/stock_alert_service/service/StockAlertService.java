package com.aamish.stock_alert_service.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;

import com.aamish.stock_alert_service.entity.StockAlert;
import com.aamish.stock_alert_service.repository.StockAlertRepository;

@Service
public class StockAlertService {
  @Autowired
  private StockAlertRepository repo;
  public StockAlert createAlert(StockAlert alert) {
	  alert.setTriggered(false);
	  return repo.save(alert);
  }
public StockAlert getById(long id) {
	// TODO Auto-generated method stub
	return repo.findById(id).orElse(null);
}
public List<StockAlert>getPendingAlerts(){
	return repo.findByTriggeredFalse();
}
public void save(StockAlert alert) {
	repo.save(alert);
}
public List<StockAlert> getAll() {
	return repo.findAll();
}
public StockAlert updateAlert(long id,StockAlert alert) {
	StockAlert Alert=repo.findById(id).orElseThrow();
	if(Alert!=null) {
		Alert.setConditionType(alert.getConditionType());
		Alert.setEmail(alert.getEmail());
		Alert.setSymbol(alert.getSymbol());
		Alert.setTargetPrice(alert.getTargetPrice());
		Alert.setTriggered(alert.isTriggered());
	}
	return repo.save(Alert);
}
public ResponseEntity<?> deleteAlertById(long id) {
	StockAlert alert=repo.findById(id).orElse(null);
	if(alert==null)return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
	repo.deleteById(id);
	return new ResponseEntity<>(HttpStatus.OK);
}
}
