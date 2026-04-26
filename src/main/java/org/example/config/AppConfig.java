package org.example.config;

import org.example.integration.ReportFormatter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;

@Configuration
@PropertySource("classpath:custom.properties")
public class AppConfig {

    @Bean
    ReportFormatter reportFormatter() {
        return new ReportFormatter(" | ");
    }
}
