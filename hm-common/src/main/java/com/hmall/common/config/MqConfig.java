package com.hmall.common.config;

import org.springframework.amqp.support.converter.Jackson2JsonMessageConverter;
import org.springframework.amqp.support.converter.MessageConverter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class MqConfig {
    @Bean
    public MessageConverter jackson2JsonMessageConverter() {
        // 消息转换器 配置后采用第三方库JSON转换，而不是JDK自带的序列化
        return new Jackson2JsonMessageConverter();
    }
}
