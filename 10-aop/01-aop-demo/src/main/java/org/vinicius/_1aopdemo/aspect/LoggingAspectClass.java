package org.vinicius._1aopdemo.aspect;


import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class LoggingAspectClass {
    @Before("execution(* org.vinicius._1aopdemo.dao.*.*(..))")
    public void beforeAdd(){
        System.out.println("\n===>> Executing @Before on addAccount()");
    }


}

