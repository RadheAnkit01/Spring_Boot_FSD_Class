package org.example;

import org.apache.commons.logging.impl.LogFactoryImpl;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@ComponentScan
public class AppConfig {
    @Bean
    public LogFactoryImpl logFactory(){
        return new LogFactoryImpl();
    }
}
