package org.vinicius._1aopdemo.dao;

import org.vinicius._1aopdemo.entity.Account;

public interface AccountDAO {
    void addAccount(Account account, boolean vipFlag);
}
