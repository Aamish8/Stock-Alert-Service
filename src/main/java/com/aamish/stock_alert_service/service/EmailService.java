package com.aamish.stock_alert_service.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class EmailService {
  @Autowired
  private JavaMailSender mailSender;
  public void sendAlertMail(String toEmail,String symbol,double currentPrice,
		 double targetPrice,String conditionType) {
	     SimpleMailMessage message=new SimpleMailMessage();
	     message.setTo(toEmail);
	     message.setSubject("Stock Alert Triggered");
	     message.setText("Stock Alert Triggered!\n\n"
	    		 + "Symbol: "+symbol
	    		 + "\nCurrent Price: "+currentPrice
	    		 + "\nTarget Price: "+targetPrice
	    		 + "\nCondition: "+conditionType);
	     mailSender.send(message);
	     System.out.println("Mail Sent Successfully");
  }
}
