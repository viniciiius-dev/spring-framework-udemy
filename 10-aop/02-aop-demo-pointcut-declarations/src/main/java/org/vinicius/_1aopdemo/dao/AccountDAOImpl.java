package org.vinicius._1aopdemo.dao;

import org.springframework.stereotype.Repository;
import org.vinicius._1aopdemo.entity.Account;

import java.util.ArrayList;
import java.util.List;

@Repository
public class AccountDAOImpl implements AccountDAO {
    @Override
    public void getLevel(Account account) {
        System.out.println(account.getLevel());
    }

    @Override
    public void getName(Account account) {
        System.out.println(account.getName());
    }

    @Override
    public void addAccount(Account account, boolean vipFlag) {
        System.out.println(getClass() + ": DOING MY DB WORK: ADD ACCOUNT");
    }

    @Override
    public List<Account> findAccounts() {
        List<Account> accounts = new ArrayList<>();
        // create sample accounts
        Account account1 = new Account("999", "Vinicius");
        Account account2 = new Account("5", "Gustavo");
        Account account3 = new Account("2", "Arthur");
        // add accounts to accounts
        accounts.add(account1);
        accounts.add(account2);
        accounts.add(account3);

        return accounts;
    }

    @Override
    public List<Account> findAccounts(boolean tripWire) {

        // for academic purposes ... simulate an exception
        if (tripWire) {
            throw new RuntimeException("No soup for you!!!");
        }

        List<Account> myAccounts = new ArrayList<>();

        // create sample accounts
        Account temp1 = new Account("John", "Silver");
        Account temp2 = new Account("Madhu", "Platinum");
        Account temp3 = new Account("Luca", "Gold");

        // add them to our accounts list
        myAccounts.add(temp1);
        myAccounts.add(temp2);
        myAccounts.add(temp3);

        return myAccounts;
    }


}
