package org.vinicius._1aopdemo;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.vinicius._1aopdemo.dao.AccountDAO;
import org.vinicius._1aopdemo.dao.MembershipDAO;
import org.vinicius._1aopdemo.entity.Account;

import java.lang.reflect.Member;

@SpringBootApplication
public class Application {

    public static void main(String[] args) {
        SpringApplication.run(Application.class, args);
    }
    @Bean
    public CommandLineRunner commandLineRunner(AccountDAO accountDAO, MembershipDAO membershipDAO){
        return runner -> {

            demoTheBeforeAdvice(accountDAO, membershipDAO);

        };
    }

    private void demoTheBeforeAdvice(AccountDAO accountDAO, MembershipDAO membershipDAO){
        //call business method
        accountDAO.addAccount(new Account(), true);
        membershipDAO.addSillyMember();
    }


}
