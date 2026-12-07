package org.vinicius._1aopdemo.dao;

import org.springframework.stereotype.Repository;

@Repository
public class MembershipDAOImpl implements MembershipDAO {
    @Override
    public void addSillyMember() {
        System.out.println(getClass() + ": DOING MY DB WORK: ADD MEMBERSHIP ACCOUNT");
    }
}
