package org.vinicius._1aopdemo.dao;

import org.vinicius._1aopdemo.entity.Account;

import java.util.List;

public interface AccountDAO {
    void addAccount(Account account, boolean vipFlag);
    void getName(Account account);
    void getLevel(Account account);
    List<Account> findAccounts();
    List<Account> findAccounts(boolean tripWire);
}
