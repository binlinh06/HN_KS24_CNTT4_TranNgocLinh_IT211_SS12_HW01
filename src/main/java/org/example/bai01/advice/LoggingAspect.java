package org.example.bai01.advice;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.*;
import org.springframework.stereotype.Component;

import java.util.Arrays;

@Aspect
@Component
public class LoggingAspect {

    // BEFORE
    @Before("execution(*  org.example.bai01.controller.*.*(..))")
    public void logBeforeController(JoinPoint joinPoint) {

        System.out.println("===== BEFORE =====");

        System.out.println("Method: "
                + joinPoint.getSignature().getName());

        System.out.println("Arguments: "
                + Arrays.toString(joinPoint.getArgs()));
    }

    // AFTER RETURNING
    @AfterReturning(
            pointcut = "execution(* org.example.bai01.service.*.*(..))",
            returning = "result"
    )
    public void logAfterReturning(
            JoinPoint joinPoint,
            Object result) {

        System.out.println("===== AFTER RETURNING =====");

        System.out.println("Method: "
                + joinPoint.getSignature().getName());

        System.out.println("Return: " + result);
    }

    // AROUND
    @Around("execution(*org.example.bai01.controller.*.*(..))")
    public Object logExecutionTime(
            ProceedingJoinPoint joinPoint)
            throws Throwable {

        long start = System.currentTimeMillis();

        Object result = joinPoint.proceed();

        long end = System.currentTimeMillis();

        System.out.println("===== AROUND =====");

        System.out.println("Method: "
                + joinPoint.getSignature().getName());

        System.out.println("Execution Time: "
                + (end - start) + " ms");

        return result;
    }
}