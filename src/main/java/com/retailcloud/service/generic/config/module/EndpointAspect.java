package com.retailcloud.service.generic.config.module;


import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;



@Aspect
@Order(1)
@Component
@Slf4j
public class EndpointAspect {

    private final ObjectMapper mapper;

    @Autowired
    public EndpointAspect(ObjectMapper mapper) {
        this.mapper = mapper;
    }

    @Before("within(com.retailcloud.service.generic.endpoint..*)")
    public void endpointBefore(JoinPoint p) {
        Object[] signatureArgs = p.getArgs();
        mapper.enable(SerializationFeature.INDENT_OUTPUT);
        try {
            log.info(p.getTarget().getClass().getSimpleName() + " " + p.getSignature().getName() + " START");
            if (signatureArgs[0] != null) {
                log.info("\nRequest object: \n" + mapper.writeValueAsString(signatureArgs[0]));
            }
        } catch (Exception ignored) {
        }
    }

    @AfterReturning(value = ("within(com.retailcloud.service.generic.endpoint..*)"),
            returning = "returnValue")
    public void endpointAfterReturning(JoinPoint p, Object returnValue) {
        if ( log.isDebugEnabled() ) {
            mapper.enable(SerializationFeature.INDENT_OUTPUT);
            try {
                log.debug("\nResponse object: \n" + mapper.writeValueAsString(returnValue));
                log.debug(p.getTarget().getClass().getSimpleName() + " " + p.getSignature().getName() + " END");
            } catch (Exception e) {
                System.out.println(e.getMessage());
            }
        }
    }


    @AfterThrowing(pointcut = ("within(com.retailcloud.service.generic.endpoint..*)"), throwing = "e")
    public void endpointAfterThrowing(JoinPoint p, Exception e) throws Exception {
        try {
            System.out.println(e.getMessage());
            e.printStackTrace();
            log.error(p.getTarget().getClass().getSimpleName() + " " + p.getSignature().getName() + " " + e.getMessage());
        } catch ( Exception ignored ) {
        }
    }
}
