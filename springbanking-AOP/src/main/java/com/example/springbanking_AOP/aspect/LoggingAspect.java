package com.example.springbanking_AOP.aspect;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class LoggingAspect {
    // execution
    @Before("execution(* com.example.springbanking_AOP.service.*.*(..))")
    public void logExecution(JoinPoint joinPoint){
        System.out.println("Executing service method:" +joinPoint.getSignature().getName());

    }
    // within
    @Before("within(com.example.springbanking_AOP.service..*)")
    public void logWithinPackage() {
        System.out.println("Method inside service package invoked");
    }
    //@within
    @Before("@within(org.springframework.stereotype.Service)")
    public void logServiceAnnotation() {
        System.out.println("Class annotated with @Service executed");
    }
    //target()
    @Before("target(com.example.springbanking_AOP.service.BankService)")
    public void logTargetBankService() {
        System.out.println("Target object is BankService");
    }
    //@annotation
    @Before("@annotation(com.example.springbanking_AOP.annotation.TrackExecution)")
    public void logTrackedMethods() {
        System.out.println("Tracked method executed");
    }

}
