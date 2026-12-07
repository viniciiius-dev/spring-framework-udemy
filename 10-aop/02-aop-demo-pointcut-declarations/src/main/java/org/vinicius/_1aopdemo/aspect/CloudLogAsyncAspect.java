package org.vinicius._1aopdemo.aspect;

import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

@Aspect
@Component
@Order(1)
public class CloudLogAsyncAspect {

    @Before("org.vinicius._1aopdemo.aspect.SharedPointcuts.forDaoPackageExcludeGetAndSet()")
    public void logToCloudAsync(){
        System.out.println("\n===>> Logging to cloud in async fashion.");
    }
}
