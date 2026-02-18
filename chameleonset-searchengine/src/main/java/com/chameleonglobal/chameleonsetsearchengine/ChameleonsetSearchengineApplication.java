package com.chameleonglobal.chameleonsetsearchengine;

import com.chameleonglobal.chameleonsetsearchengine.domain.redis.CalculatedPrice;
import com.redis.om.spring.annotations.EnableRedisDocumentRepositories;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.loadbalancer.LoadBalanced;
import org.springframework.context.annotation.Bean;
import org.springframework.data.redis.core.convert.KeyspaceConfiguration;
import org.springframework.web.client.RestTemplate;

import java.util.Arrays;

@SpringBootApplication
@EnableRedisDocumentRepositories(keyspaceConfiguration = ChameleonsetSearchengineApplication.MyKeyspaceConfiguration.class)
public class ChameleonsetSearchengineApplication {

    public static void main(String[] args) {
        SpringApplication.run(ChameleonsetSearchengineApplication.class, args);
    }

    @Bean
    @LoadBalanced
    public RestTemplate restTemplate() {
        return new RestTemplate();
    }

    public static class MyKeyspaceConfiguration extends KeyspaceConfiguration {
        @Override
        protected Iterable<KeyspaceConfiguration.KeyspaceSettings> initialConfiguration() {
            return Arrays.asList(
                    new KeyspaceSettings(CalculatedPrice.class, "calculated_price")
            );
        }
    }

    @Bean
    public RestTemplate externalRestTemplate() {
        return new RestTemplate();
    }

}
