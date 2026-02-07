package com.microservices.returngoods;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.kafka.annotation.EnableKafka;

@SpringBootApplication
@EnableKafka
public class ReturnGoodsServiceApplication {
    public static void main(String[] args) {
        SpringApplication.run(ReturnGoodsServiceApplication.class, args);
    }
}

