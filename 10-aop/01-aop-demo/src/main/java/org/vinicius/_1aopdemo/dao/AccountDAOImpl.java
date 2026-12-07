package org.vinicius._1aopdemo.dao;

import org.springframework.stereotype.Repository;
import org.vinicius._1aopdemo.entity.Account;

@Repository
public class AccountDAOImpl implements AccountDAO {
    @Override
    public void addAccount(Account account, boolean vipFlag) {
        System.out.println(getClass() + ": DOING MY DB WORK: ADD ACCOUNT");
    }
}
