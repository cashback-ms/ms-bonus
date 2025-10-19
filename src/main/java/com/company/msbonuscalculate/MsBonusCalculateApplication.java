package com.company.msbonuscalculate;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@EnableFeignClients(basePackages = {"com.company.msbonuscalculate.client"})
@SpringBootApplication
public class MsBonusCalculateApplication {

    public static void main(String[] args) {
        SpringApplication.run(MsBonusCalculateApplication.class, args);
    }

}
