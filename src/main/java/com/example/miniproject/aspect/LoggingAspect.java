package com.example.miniproject.aspect;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class LoggingAspect {

    private static final Logger logger = LoggerFactory.getLogger(LoggingAspect.class);

    @Before("execution(* com.example.miniproject.controller.*.*(..))")
    public void beforeControllerMethod() {

        logger.info("Controller method is called");
    }

    @AfterReturning(
            pointcut = "execution(* com.example.miniproject.service.*.*(..))",
            returning = "result"
    )
    public void afterReturningServiceMethod(Object result) {

        logger.info("Method returned: {}", result);
    }

    @Around("execution(* com.example.miniproject.controller.*.*(..))")
    public Object measureExecutionTime(ProceedingJoinPoint joinPoint) throws Throwable {

        long start = System.currentTimeMillis();

        Object result = joinPoint.proceed();

        long end = System.currentTimeMillis();

        logger.info("Execution time: {} ms", end - start);

        return result;
    }

}