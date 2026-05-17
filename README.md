# Stock Alert Service 🚀

A backend application built using Spring Boot that allows users to create stock price alerts and receive email notifications when stock conditions are met.

## 📌 Project Overview

This project monitors stock prices using an external stock API and automatically triggers alerts when the target condition is satisfied.

Users can:

- Create stock alerts
- Receive email notifications
- Track stock prices automatically
- Store alerts in database
- Use Redis caching for performance optimization

---

## ✨ Features

✅ Create Stock Alerts  
✅ Get All Alerts  
✅ Get Alert By ID  
✅ Update Alert  
✅ Delete Alert  
✅ Email Notification System  
✅ Stock Price Monitoring Scheduler  
✅ Redis Caching  
✅ External API Integration  
✅ MySQL Database Persistence

---

## 🛠 Tech Stack

- **Java**
- **Spring Boot**
- **Spring Data JPA / Hibernate**
- **MySQL**
- **Redis**
- **Spring Scheduler**
- **Spring Mail (SMTP)**
- **Alpha Vantage API**
- **Maven**

---

## ⚙️ How It Works

1. User creates a stock alert.

Example:

```json
{
  "symbol": "AAPL",
  "targetPrice": 250,
  "conditionType": "ABOVE",
  "email": "user@gmail.com"
}
2. Scheduler runs every few seconds.
3.Current stock price is fetched using Alpha Vantage API.
4.Redis cache is checked to avoid unnecessary API calls.
If alert condition matches:
Alert is marked as triggered
Email notification is sent automatically
📡 API Endpoints
Create Alert
POST /api/alert
Get All Alerts
GET /api/alert/getAllAlerts
Get Alert By Id
GET /api/alert/getById/{id}
Update Alert
PUT /api/alert/update/{id}
Delete Alert
DELETE /api/alert/deleteById/{id}
🗄 Database

Database used:

MySQL

Database name:

stock_alert_db
🔥 Caching with Redis

Redis is used to cache stock prices temporarily to:

Reduce API calls
Avoid API rate limits
Improve performance
📧 Email Notifications

Email alerts are sent using:

Spring Mail + Gmail SMTP

Users receive automatic stock alerts when their condition is triggered.

Example Email:

Stock Alert Triggered!

Symbol: TSLA
Current Price: 422.24
Target Price: 100.0
Condition: ABOVE
🔐 Configuration

Add the following values in application.properties:

spring.datasource.password=YOUR_PASSWORD

alphavantage.api.key=YOUR_API_KEY

spring.mail.username=YOUR_EMAIL
spring.mail.password=YOUR_APP_PASSWORD
Future Improvements
Swagger API Documentation
Docker Support
Kafka-based Event Processing
User Authentication
Retry Mechanism for API Failures
👨‍💻 Author

-Aamish
