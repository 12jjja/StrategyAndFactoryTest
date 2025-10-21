package com.xmut.strategyandfactory.strategyandfactory.strategy;

import org.springframework.stereotype.Component;

@Component
public class AccountLoginStrategy implements LoginStrategy{
    @Override
    public boolean login(String username, String password) {
        System.out.println("通过账号登录");
        return true;
    }

    @Override
    public String getType() {
        return "account";
    }
}
