package com.hmall.cart.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Data
@Component
@ConfigurationProperties(prefix = "hm.cart")
// nacos 热更新 nacos也需要配置 hm:cart:maxItems: xxx
public class CartProperties {
    private int maxItems;
}
