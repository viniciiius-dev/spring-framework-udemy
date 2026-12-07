package org.vinicius._1aopdemo.aspect;


import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
import org.aspectj.lang.reflect.MethodSignature;
import org.vinicius._1aopdemo.entity.Account;

import java.util.List;

@Aspect
@Component
@Order(2)
public class LoggingAspectClass {


    @Before("org.vinicius._1aopdemo.aspect.SharedPointcuts.forDaoPackageExcludeGetAndSet()")
    public void beforeAdd(JoinPoint joinPoint){
        System.out.println("\n===>> Executing @Before on addAccount()");
        MethodSignature methodSig = (MethodSignature) joinPoint.getSignature();
        System.out.println("Method: " + methodSig);

        Object[] listOfParams = joinPoint.getArgs();
        for (Object param : listOfParams){
            if (param instanceof Account){
                Account account = (Account) param;
                System.out.println("account name: " + account.getName());
                System.out.println("account level: " + account.getLevel());

            }
            else{
                System.out.println(param);
            }
        }


    }

    @AfterThrowing(
            pointcut = "execution(* org.vinicius._1aopdemo.dao.AccountDAO.findAccounts(..))",
            throwing = "theExc")
    public void afterThrowingFindAccountsAdvice(
            JoinPoint theJoinPoint, Throwable theExc) {

        // print out which method we are advising on
        String method = theJoinPoint.getSignature().toShortString();
        System.out.println("\n=====>>> Executing @AfterThrowing on method: " + method);

        // log the exception
        System.out.println("\n=====>>> The exception is: " + theExc);
    }


    @AfterReturning(pointcut = "execution(* org.vinicius._1aopdemo.dao.AccountDAO.findAccounts(..))", returning =
            "result")
    public void afterReturning(JoinPoint joinPoint, List<Account> result){
        System.out.println("Executing afterReturning on Method: "+joinPoint.getSignature().toShortString());

        if (!result.isEmpty()){
            for (Account account : result){
                account.setName(account.getName().toUpperCase());
            }
        }
        System.out.println("Result is: "+ result);


    }



}

