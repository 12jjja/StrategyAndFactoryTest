package com.xmut.strategyandfactory.strategyandfactory.controller;


import com.xmut.strategyandfactory.strategyandfactory.factory.LoginFactory;
import com.xmut.strategyandfactory.strategyandfactory.strategy.LoginStrategy;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/login")
public class LoginController {

    @Autowired
    private LoginFactory loginFactory;

    @PostMapping
    public String login(@RequestParam("username") String username,
                        @RequestParam("password") String password,
                        @RequestParam("type")String type) {
        // 获取策略对象
        LoginStrategy strategy = loginFactory.getStrategy(type);
        // 执行策略
        boolean result = strategy.login(username, password);
        return result ? "登录成功" : "登录失败";
    }
}
