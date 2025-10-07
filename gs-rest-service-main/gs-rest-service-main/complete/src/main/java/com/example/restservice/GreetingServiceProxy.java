package com.example.restservice;

import org.springframework.stereotype.Component;

@Component
public class GreetingServiceProxy {

    private final GreetingService greetingService;

    public GreetingServiceProxy(GreetingService greetingService) {
        this.greetingService = greetingService;
    }

    public String getGreeting(String name) {
        System.out.println("Generando saludo para " + name); // siempre se imprime
        return greetingService.generateGreeting(name); // cachea solo la primera vez
    }
}
