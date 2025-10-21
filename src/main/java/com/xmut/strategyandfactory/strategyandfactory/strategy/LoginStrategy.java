package com.xmut.strategyandfactory.strategyandfactory.strategy;

public interface LoginStrategy {
    boolean login(String username, String password);

    String getType(); // 返回策略类型，比如 "password"、"sms"
}
