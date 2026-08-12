package com.jet.redisbook2;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;

@SpringBootApplication

public class RedisBook2Application {

    public static void main(String[] args) {
        SpringApplication.run(RedisBook2Application.class, args);
    }

}
