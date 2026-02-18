package com.chameleonglobal.chameleonsetinttravelconnection;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.loadbalancer.LoadBalanced;
import org.springframework.context.annotation.Bean;
import org.springframework.web.client.RestTemplate;

@SpringBootApplication
public class ChameleonsetIntTravelconnectionApplication {

    public static void main(String[] args) {
        SpringApplication.run(ChameleonsetIntTravelconnectionApplication.class, args);
    }

    @Bean
    public RestTemplate restTemplate () {
        return new RestTemplate();
    }

}
