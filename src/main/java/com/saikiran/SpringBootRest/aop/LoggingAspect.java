package com.saikiran.SpringBootRest.aop;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Component
@Aspect
public class LoggingAspect {

    private static final Logger LOGGER= LoggerFactory.getLogger(LoggingAspect.class);

    @Before("execution(*  com.saikiran.SpringBootRest.service.JobService.getJob*(..))||execution(*  com.saikiran.SpringBootRest.service.JobService.updateJob*(..))")
    public void logMethodCall(JoinPoint jp){
        LOGGER.info("method called "+jp.getSignature().getName());
    }

    @After("execution(*  com.saikiran.SpringBootRest.service.JobService.getJob*(..))||execution(*  com.saikiran.SpringBootRest.service.JobService.updateJob*(..))")
    public void logMethodExecuted(JoinPoint jp){
        LOGGER.info("method Executed "+jp.getSignature().getName());
    }

    @AfterThrowing("execution(*  com.saikiran.SpringBootRest.service.JobService.getJob*(..))||execution(*  com.saikiran.SpringBootRest.service.JobService.updateJob*(..))")
    public void logMethodCrashed(JoinPoint jp){
        LOGGER.info("method has some issues "+jp.getSignature().getName());
    }

    @AfterReturning("execution(*  com.saikiran.SpringBootRest.service.JobService.getJob*(..))||execution(*  com.saikiran.SpringBootRest.service.JobService.updateJob*(..))")
    public void logMethodReturning(JoinPoint jp){
        LOGGER.info("method executed succesfully "+jp.getSignature().getName());
    }

}
