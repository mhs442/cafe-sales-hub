package com.cafe.saleshub;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableFeignClients
public class CafeSalesHubApplication {

    public static void main(String[] args) {
        SpringApplication.run(CafeSalesHubApplication.class, args);
    }

}
