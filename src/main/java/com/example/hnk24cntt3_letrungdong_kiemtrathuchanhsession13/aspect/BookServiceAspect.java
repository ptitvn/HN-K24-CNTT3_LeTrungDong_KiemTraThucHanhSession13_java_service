package com.example.hnk24cntt3_letrungdong_kiemtrathuchanhsession13.aspect;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.*;
import org.springframework.stereotype.Component;

@Aspect
@Component
@Slf4j
public class BookServiceAspect {

    @Before("execution(* com.example.hnk24cntt3_letrungdong_kiemtrathuchanhsession13.service.*.*(..))")
    public void logBefore(JoinPoint joinPoint) {
        log.info("Executing method: {} with args {}", joinPoint.getSignature(), joinPoint.getArgs());
    }

    @AfterReturning(pointcut = "execution(* com.example.hnk24cntt3_letrungdong_kiemtrathuchanhsession13.service.*.*(..))", returning = "result")
    public void logAfterReturning(JoinPoint joinPoint, Object result) {
        log.info("Method {} returned {}", joinPoint.getSignature(), result);
    }

    @AfterThrowing(pointcut = "execution(* com.example.hnk24cntt3_letrungdong_kiemtrathuchanhsession13.service.*.*(..))", throwing = "ex")
    public void logAfterThrowing(JoinPoint joinPoint, Throwable ex) {
        log.error("Method {} threw exception {}", joinPoint.getSignature(), ex.getMessage());
    }
}

