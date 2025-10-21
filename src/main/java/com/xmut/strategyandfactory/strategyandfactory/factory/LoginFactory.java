package com.xmut.strategyandfactory.strategyandfactory.factory;

import com.xmut.strategyandfactory.strategyandfactory.config.LoginProperties;
import com.xmut.strategyandfactory.strategyandfactory.strategy.LoginStrategy;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContext;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

@Component
public class LoginFactory {
    private final Map<String, LoginStrategy> strategyMap = new HashMap<>();

    @Autowired
    private LoginFactory (ApplicationContext context, LoginProperties properties) {
        Map<String, LoginStrategy> beansOfType = context.getBeansOfType(LoginStrategy.class);
        for (LoginStrategy strategy : beansOfType.values()) {
            if (properties.getEnabledStrategies().contains(strategy.getType())) {
                strategyMap.put(strategy.getType(), strategy);
            }
        }
    }

    public LoginStrategy getStrategy(String type) {
        return strategyMap.get(type);
    }

    public Collection<LoginStrategy> getAllEnabledStrategies() {
        return strategyMap.values();
    }
}
