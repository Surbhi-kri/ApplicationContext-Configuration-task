package org.example.scope;

import java.util.UUID;

import jakarta.annotation.PreDestroy;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component
@Scope("prototype")
public class PrototypeTask {

    private final String id = UUID.randomUUID().toString();

    public String getId() {
        return id;
    }

    @PreDestroy
    public void cleanup() {
        System.out.println("Prototype cleanup called for " + id);
    }
}
