package com.example.demo;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
public class HelloController {

@GetMapping("/")
public String home() {
        return "Hello Mukesh! Your Spring Boot app is running 🚀";
    }

@GetMapping("/api/hello")
   public String helloApi() {
        return "Hello from REST API!";
    }

}


