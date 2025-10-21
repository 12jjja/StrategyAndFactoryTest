package com.xmut.strategyandfactory.strategyandfactory.strategy;

import org.springframework.stereotype.Component;

@Component
public class WechatLoginStrategy implements LoginStrategy{
    @Override
    public boolean login(String username, String password) {
        System.out.println("微信登录");
        return true;
    }

    @Override
    public String getType() {
        return "wechat";
    }
}
