package com.etc.config;

import com.etc.pattern.observer.*;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AppConfig {

    @Bean
    public ObjectMapper objectMapper() {
        ObjectMapper mapper = new ObjectMapper();
        mapper.registerModule(new JavaTimeModule());
        return mapper;
    }

    @Bean
    public CommandLineRunner initObservers(TollEventSubject subject) {
        return args -> {
            // 初始化观察者
            subject.attach(new SmsNotificationObserver());
            subject.attach(new BillGeneratorObserver());
            subject.attach(new LowBalanceObserver());
        };
    }
}
