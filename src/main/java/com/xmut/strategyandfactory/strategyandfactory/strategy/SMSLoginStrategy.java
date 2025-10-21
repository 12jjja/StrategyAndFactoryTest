package com.xmut.strategyandfactory.strategyandfactory.strategy;

import org.springframework.stereotype.Component;

@Component
public class SMSLoginStrategy implements LoginStrategy{
    @Override
    public boolean login(String username, String password) {
        System.out.println("通过邮箱登录");
        return true;
    }

    @Override
    public String getType() {
        return "sms";
    }
}
