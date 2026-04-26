# Application Context Configuration Assignment

This project is a minimal Spring Boot implementation of the assignment topics around Spring configuration, bean wiring, scopes, profiles, properties, and environment inspection.

## What This Project Demonstrates

- `@Component`, `@Service`, and `@Configuration`
- constructor-based dependency injection
- classpath component scanning
- singleton and prototype bean scopes
- `@PropertySource`
- `@ConfigurationProperties`
- Spring profiles: `local`, `dev`, and `prod`
- SpEL-based property splitting into a `String[]`
- startup inspection with `CommandLineRunner`

## Project Structure

- `config`
  - Spring configuration and startup runner
- `properties`
  - grouped configuration classes
- `service`
  - service-layer beans
- `repository`
  - component-scanned repository bean
- `scope`
  - prototype scope example
- `integration`
  - regular object registered through a `@Bean` factory method

## Profile Setup

Default profile:

- `local`

Available profiles:

- `local`: uses H2-style datasource values
- `dev`: uses PostgreSQL-style datasource values
- `prod`: reads datasource values from environment variables

Run examples:

```bash
./mvnw spring-boot:run
./mvnw spring-boot:run -Dspring-boot.run.profiles=dev
DB_URL=jdbc:postgresql://db:5432/app DB_USERNAME=app DB_PASSWORD=secret ./mvnw spring-boot:run -Dspring-boot.run.profiles=prod
```

If Maven wrapper is not present, use:

```bash
mvn spring-boot:run
```

## Assignment Questions

### 1. What is the difference between `@Configuration`, `@Component`, and `@Service`?

- `@Component` is a generic stereotype for any Spring-managed bean.
- `@Service` is a specialization of `@Component` used for service-layer or business-logic classes.
- `@Configuration` marks a configuration class that defines beans, usually through `@Bean` methods.

### 2. How can we customize the component scanning process?

We can customize scanning with:

- `@ComponentScan(basePackages = "...")`
- `@SpringBootApplication(scanBasePackages = "...")`
- include and exclude filters on `@ComponentScan`
- manual bean registration with `@Bean` when scanning is not desired

### 3. What value will a property have if it is defined in two different active profiles?

The property value from the higher-precedence property source wins. In practice, the later or stronger source overrides the earlier one.

### 4. Why would we use factory beans instead of regular beans?

Factory-based registration is useful when object construction is not trivial, when the object comes from a third-party class, or when initialization logic should stay centralized in configuration.

### 5. How can we override any property defined in a `.properties` file?

Higher-precedence sources override file values, for example:

- environment variables
- JVM system properties
- command-line arguments

### 6. Does `@PreDestroy` get called for a prototype bean?

No. Spring does not automatically manage the full destruction lifecycle of prototype-scoped beans after it hands them to the application.

## Exercise Mapping

### Define beans and organize configuration sensibly

This project splits beans by responsibility:

- [`AppConfig`](/Users/sukumari/Desktop/Application-Context-Configuration-task/src/main/java/org/example/config/AppConfig.java:1)
- [`CourseRepository`](/Users/sukumari/Desktop/Application-Context-Configuration-task/src/main/java/org/example/repository/CourseRepository.java:1)
- [`CourseService`](/Users/sukumari/Desktop/Application-Context-Configuration-task/src/main/java/org/example/service/CourseService.java:1)
- [`DatabaseDetailsService`](/Users/sukumari/Desktop/Application-Context-Configuration-task/src/main/java/org/example/service/DatabaseDetailsService.java:1)

### Implement `dev` and `local` profiles

Profile-specific datasource values are defined in:

- [`application-local.properties`](/Users/sukumari/Desktop/Application-Context-Configuration-task/src/main/resources/application-local.properties:1)
- [`application-dev.properties`](/Users/sukumari/Desktop/Application-Context-Configuration-task/src/main/resources/application-dev.properties:1)

### Implement `prod` profile with environment variables

The production profile reads values from:

- `DB_URL`
- `DB_USERNAME`
- `DB_PASSWORD`

Configured in:

- [`application-prod.properties`](/Users/sukumari/Desktop/Application-Context-Configuration-task/src/main/resources/application-prod.properties:1)

### Use SpEL to read `-` separated values into a `String[]`

Implemented in:

- [`ApplicationProperties`](/Users/sukumari/Desktop/Application-Context-Configuration-task/src/main/java/org/example/properties/ApplicationProperties.java:1)

Property:

- `app.roles=ADMIN-TRAINER-STUDENT`

### Use `@ConfigurationProperties` to read date and time formats

Implemented in:

- [`ScheduleProperties`](/Users/sukumari/Desktop/Application-Context-Configuration-task/src/main/java/org/example/properties/ScheduleProperties.java:1)

### Print environment properties and bean names with `CommandLineRunner`

Implemented in:

- [`StartupRunner`](/Users/sukumari/Desktop/Application-Context-Configuration-task/src/main/java/org/example/config/StartupRunner.java:1)

## Notes

- The project stores database settings under `app.datasource.*` to demonstrate profile-driven external configuration without requiring a real datasource bean to be created at startup.
- The prototype bean includes `@PreDestroy` only to illustrate the lifecycle concept discussed in the theory questions.
