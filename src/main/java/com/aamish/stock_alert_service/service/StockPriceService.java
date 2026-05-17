package com.aamish.stock_alert_service.service;
import java.time.Duration;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class StockPriceService {
    @Value("${alphavantage.api.key}")
    private String apikey;
    RestTemplate restTemplate=new RestTemplate();
    @Autowired
    private StringRedisTemplate redisTemplate;
    public double getCurrentPrice(String symbol) {
    	String key="Symbol: "+symbol;
    	String cachedPrice=redisTemplate.opsForValue().get(key);
    	if(cachedPrice!=null) {
    		System.out.println("Price from Redis Cache: ");
    		return Double.parseDouble(cachedPrice);
    	}
    	String url="https://www.alphavantage.co/query"
    				+"?function=GLOBAL_QUOTE"
    				+"&symbol=" + symbol
    				+"&apikey=" + apikey;
		Map<String,Object> response=restTemplate.getForObject(url,Map.class);
		if(response.containsKey("Note")){
		    System.out.println(
		        "API limit reached"
		    );
		    return -1;
		}
		Object quoteObj=response.get("Global Quote");
		if(quoteObj==null)throw new RuntimeException("Invalid Stock Symbol");
		Map quote=(Map<String,Object>)quoteObj;
		Object price=quote.get("05. price");
		if(price==null)throw new RuntimeException("Price Not Found");
    	 double currentPrice=Double.parseDouble(price.toString());
    	 redisTemplate.opsForValue().set(key,String.valueOf(currentPrice),Duration.ofSeconds(30));
    	 System.out.println("Price from API");
    	 return currentPrice;
    }
}
