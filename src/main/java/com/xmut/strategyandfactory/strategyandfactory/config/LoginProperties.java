package com.xmut.strategyandfactory.strategyandfactory.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

import java.util.List;

@ConfigurationProperties(prefix = "login")
@Component
@Data
public class LoginProperties {
    private List<String> enabledStrategies;
}
