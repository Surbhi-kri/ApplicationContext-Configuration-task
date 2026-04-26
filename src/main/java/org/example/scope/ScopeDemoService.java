package org.example.scope;

import org.springframework.beans.factory.ObjectProvider;
import org.springframework.stereotype.Service;

@Service
public class ScopeDemoService {

    private final ObjectProvider<PrototypeTask> prototypeTaskProvider;

    public ScopeDemoService(ObjectProvider<PrototypeTask> prototypeTaskProvider) {
        this.prototypeTaskProvider = prototypeTaskProvider;
    }

    public void printPrototypeIds() {
        PrototypeTask first = prototypeTaskProvider.getObject();
        PrototypeTask second = prototypeTaskProvider.getObject();
        System.out.println("Prototype instance 1: " + first.getId());
        System.out.println("Prototype instance 2: " + second.getId());
    }
}
