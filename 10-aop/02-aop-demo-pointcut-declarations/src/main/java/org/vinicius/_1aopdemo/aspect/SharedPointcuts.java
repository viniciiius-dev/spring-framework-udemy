package org.vinicius._1aopdemo.aspect;

import org.aspectj.lang.annotation.Before;
import org.aspectj.lang.annotation.Pointcut;


public class SharedPointcuts {
    @Pointcut("execution(* org.vinicius._1aopdemo.dao.*.get*(..))")
    public void getter(){}

    @Pointcut("execution(* org.vinicius._1aopdemo.dao.*.set*(..))")
    public void setter(){}

    @Pointcut("execution(* org.vinicius._1aopdemo.dao.*.*(..))")
    public void forDaoPackage(){}

    @Pointcut("forDaoPackage() && !(getter() || setter())")
    public void forDaoPackageExcludeGetAndSet(){}



}
