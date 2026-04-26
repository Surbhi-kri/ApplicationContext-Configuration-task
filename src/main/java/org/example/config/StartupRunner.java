package org.example.config;

import java.util.Arrays;
import java.util.Map;
import java.util.TreeMap;

import org.example.integration.ReportFormatter;
import org.example.properties.ApplicationProperties;
import org.example.properties.ScheduleProperties;
import org.example.scope.ScopeDemoService;
import org.example.service.DatabaseDetailsService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.Bean;
import org.springframework.core.env.ConfigurableEnvironment;
import org.springframework.core.env.EnumerablePropertySource;
import org.springframework.core.env.PropertySource;
import org.springframework.stereotype.Component;

@Component
public class StartupRunner {

    @Bean
    CommandLineRunner printContextData(
            ConfigurableEnvironment environment,
            ApplicationContext applicationContext,
            ApplicationProperties applicationProperties,
            ScheduleProperties scheduleProperties,
            DatabaseDetailsService databaseDetailsService,
            ScopeDemoService scopeDemoService,
            ReportFormatter reportFormatter) {

        return args -> {
            System.out.println("=== Active Profiles ===");
            System.out.println(Arrays.toString(environment.getActiveProfiles()));

            System.out.println("=== Database Configuration ===");
            System.out.println(databaseDetailsService.describe());

            System.out.println("=== Roles Loaded Using SpEL ===");
            System.out.println(Arrays.toString(applicationProperties.getRolesArray()));

            System.out.println("=== Schedule Loaded Using @ConfigurationProperties ===");
            System.out.println(reportFormatter.format(
                    "startDate=" + scheduleProperties.getStartDate(),
                    "startTime=" + scheduleProperties.getStartTime(),
                    "createdAt=" + scheduleProperties.getCreatedAt()));

            System.out.println("=== Prototype Scope Demo ===");
            scopeDemoService.printPrototypeIds();

            System.out.println("=== Property Sources ===");
            for (PropertySource<?> propertySource : environment.getPropertySources()) {
                System.out.println(propertySource.getName());
            }

            System.out.println("=== Environment Properties ===");
            Map<String, Object> properties = new TreeMap<>();
            for (PropertySource<?> propertySource : environment.getPropertySources()) {
                if (propertySource instanceof EnumerablePropertySource<?> enumerablePropertySource) {
                    for (String propertyName : enumerablePropertySource.getPropertyNames()) {
                        properties.putIfAbsent(propertyName, environment.getProperty(propertyName));
                    }
                }
            }
            properties.forEach((key, value) -> System.out.println(key + "=" + value));

            System.out.println("=== Bean Names ===");
            String[] beanNames = applicationContext.getBeanDefinitionNames();
            Arrays.sort(beanNames);
            for (String beanName : beanNames) {
                System.out.println(beanName);
            }
        };
    }
}
