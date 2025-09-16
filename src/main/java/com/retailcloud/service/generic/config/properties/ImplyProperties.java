package com.retailcloud.service.generic.config.properties;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Configuration;

@Data
@Configuration("streamingImplyConfig")
@EnableConfigurationProperties
@ConfigurationProperties(prefix = "imply.projects.properties")
public class ImplyProperties {
    String url;
    String id;
    String token;
    String templatePath;
}