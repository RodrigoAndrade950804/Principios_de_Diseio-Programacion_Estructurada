package com.example.restservice;

import org.springframework.web.bind.annotation.*;

@RestController
@CrossOrigin(origins = "*")
public class GreetingController {

	private final GreetingServiceProxy proxy;

	public GreetingController(GreetingServiceProxy proxy) {
		this.proxy = proxy;
	}

	@GetMapping("/greeting")
	public Greeting greeting(@RequestParam(defaultValue = "World") String name) {
		String message = proxy.getGreeting(name);
		return new Greeting(System.currentTimeMillis(), message); // id único
	}
}



