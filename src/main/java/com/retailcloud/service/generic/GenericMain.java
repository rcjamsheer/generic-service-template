package com.retailcloud.service.generic;

import com.retailcloud.platform.sdk.RcPlatformSdk;
import com.retailcloud.platform.sdk.config.GRPCServerConfig;
import com.retailcloud.platform.spring.sharding.DbShards;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.web.servlet.FilterRegistrationBean;
import org.springframework.context.annotation.Bean;
import org.springframework.core.Ordered;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;
import org.springframework.web.filter.CorsFilter;

import javax.annotation.PostConstruct;
import javax.inject.Inject;
import java.util.Collections;

@SpringBootApplication (scanBasePackageClasses = {GenericMain.class, DbShards.class, RcPlatformSdk.class})
public class GenericMain {


    @Inject
    GRPCServerConfig grpcServerConfig;

    @PostConstruct
    public void configureGRPC() {
        this.grpcServerConfig.createGRPCServer(this.getClass().getPackage().getName());

    }

    public static void main(String[] args) {
        SpringApplication.run(StreamingMain.class, args);
    }

    @Bean
    public FilterRegistrationBean<CorsFilter> simpleCorsFilter() {
        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        CorsConfiguration config = new CorsConfiguration();
        config.setAllowCredentials(true);
        config.setAllowedOrigins(Collections.singletonList("*"));
        config.setAllowedMethods(Collections.singletonList("*"));
        config.setAllowedHeaders(Collections.singletonList("*"));
        source.registerCorsConfiguration("/**", config);
        FilterRegistrationBean<CorsFilter> bean = new FilterRegistrationBean<>(new CorsFilter(source));
        bean.setOrder(Ordered.HIGHEST_PRECEDENCE);
        return bean;
    }
}
