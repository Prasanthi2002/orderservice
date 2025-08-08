package com.batta.order_service.controller;

import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

import ch.qos.logback.classic.Logger;

@RestController
public class OrderController {

    private static final Logger logger = (Logger) LoggerFactory.getLogger(OrderController.class);

    @Autowired
    private RestTemplate restTemplate;

    @GetMapping("/order")
    public String placeOrder() {
        logger.info("Order service called");
        String response = restTemplate.getForObject("http://localhost:8082/payment", String.class);
        return "Order placed → " + response;
    }

 
}