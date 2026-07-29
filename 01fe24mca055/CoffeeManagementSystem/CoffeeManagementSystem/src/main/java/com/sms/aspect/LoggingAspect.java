package com.sms.aspect;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.*;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class LoggingAspect {

@Before("execution(* com.sms.service.*.*(..))")
public void before(){
    System.out.println("Method execution started...");
}

@After("execution(* com.sms.service.*.*(..))")
public void after(){
    System.out.println("Method execution completed...");
}

@Around("execution(* com.sms.service.*.*(..))")
public Object around(ProceedingJoinPoint pjp) throws Throwable{
    long start=System.currentTimeMillis();
    Object obj=pjp.proceed();
    long end=System.currentTimeMillis();
    System.out.println("Execution time: "+(end-start)+" ms");
    return obj;
}
}