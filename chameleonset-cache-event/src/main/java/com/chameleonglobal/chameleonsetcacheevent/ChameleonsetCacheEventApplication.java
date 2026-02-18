package com.chameleonglobal.chameleonsetcacheevent;

import com.chameleonglobal.chameleonsetcacheevent.domain.redis.Competition;
import com.chameleonglobal.chameleonsetcacheevent.domain.redis.Event;
import com.redis.om.spring.annotations.EnableRedisDocumentRepositories;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.loadbalancer.LoadBalanced;
import org.springframework.context.annotation.Bean;
import org.springframework.data.redis.core.convert.KeyspaceConfiguration;
import org.springframework.web.client.RestTemplate;

import java.util.Arrays;
import java.util.Collections;

@SpringBootApplication
@EnableRedisDocumentRepositories(keyspaceConfiguration = ChameleonsetCacheEventApplication.MyKeyspaceConfiguration.class)
public class ChameleonsetCacheEventApplication {

    public static void main(String[] args) {
        SpringApplication.run(ChameleonsetCacheEventApplication.class, args);
    }

    @Bean
    public RestTemplate restTemplate() {
        return new RestTemplate();
    }

    public static class MyKeyspaceConfiguration extends KeyspaceConfiguration {
        @Override
        protected Iterable<KeyspaceConfiguration.KeyspaceSettings> initialConfiguration() {
            return Arrays.asList(
                    new KeyspaceSettings(Event.class, "event"),
                    new KeyspaceSettings(Competition.class, "competition"));
        }
    }
}
