package org.vinicius._1aopdemo;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.vinicius._1aopdemo.dao.AccountDAO;
import org.vinicius._1aopdemo.dao.MembershipDAO;
import org.vinicius._1aopdemo.entity.Account;

import java.lang.reflect.Member;
import java.util.ArrayList;
import java.util.List;

@SpringBootApplication
public class Application {

    public static void main(String[] args) {
        SpringApplication.run(Application.class, args);
    }
    @Bean
    public CommandLineRunner commandLineRunner(AccountDAO accountDAO, MembershipDAO membershipDAO){
        return runner -> {
            demoTheAfterThrowingAdvice(accountDAO);
        };
    }

    private void demoTheAfterReturningAdvice(AccountDAO accountDAO) {
        System.out.println("\n\nMain Program: After demoAfterReturningAdvice");
        System.out.println("-----");
        List<Account> accounts = accountDAO.findAccounts();
        System.out.println(accounts);
        System.out.println("-----\n");

    }

    private void demoTheAfterThrowingAdvice(AccountDAO theAccountDAO) {

        // call method to find the accounts
        List<Account> theAccounts = null;

        try {
            // add a boolean flag to simulate exceptions
            boolean tripWire = true;
            theAccounts = theAccountDAO.findAccounts(tripWire);
        }
        catch (Exception exc) {
            System.out.println("\n\nMain Program: ... caught exception: " + exc);
        }

        // display the accounts
        System.out.println("\n\nMain Program: demoTheAfterThrowingAdvice");
        System.out.println("----");

        System.out.println(theAccounts);

        System.out.println("\n");

    }


    private void demoTheBeforeAdvice(AccountDAO accountDAO, MembershipDAO membershipDAO){
        //call business method


        membershipDAO.addSillyMember();

        System.out.println("\n\n\n\ngetters/setters initialized\n\n\n\n");

        Account account = new Account();
        account.setName("vinicius");
        account.setLevel("9999");

        accountDAO.getName(account);
        accountDAO.addAccount(account, true);
    }


}
