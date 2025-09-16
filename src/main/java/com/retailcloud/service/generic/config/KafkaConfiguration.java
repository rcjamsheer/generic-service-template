package com.retailcloud.service.generic.config;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.Properties;

/**
 * @author Jamsheer
 * @Date 2/9/24
 * @Purpose:
 */
@Configuration
public class KafkaConfiguration {

    @Bean
    @ConfigurationProperties(prefix = "spring.kafka.properties")
    public Properties kafkaProperties() {
        return new Properties();
    }
}
