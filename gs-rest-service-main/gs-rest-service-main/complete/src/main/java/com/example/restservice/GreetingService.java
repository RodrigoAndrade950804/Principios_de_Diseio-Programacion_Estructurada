package com.example.restservice;

import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

@Service
public class GreetingService {

    @Cacheable("greetings")
    public String generateGreeting(String name) {
        System.out.println("Guardando nombre " + name + " en el cache"); // solo la primera vez
        simulateSlowService();
        return String.format("Hello, %s!", name);
    }

    private void simulateSlowService() {
        try {
            Thread.sleep(3000L); // simula un cálculo costoso
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}


