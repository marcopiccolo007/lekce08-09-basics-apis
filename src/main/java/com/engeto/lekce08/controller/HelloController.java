package com.engeto.lekce08.controller;

import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("hello")
public class HelloController {

    List<String> greetings = new ArrayList<>();

    @GetMapping("/czech")
    public String sayHello() {
        LocalDateTime now = LocalDateTime.now();
        return "Ahoj z controlleru. Aktualni cas z controlleru je :" + now.toString();
    }

    @GetMapping("/english")
    public String sayHelloEnglish() {
        LocalDateTime now = LocalDateTime.now();
        return "Hello from the controller. The current time from the controller is: " + now.toString();
    }

    @PutMapping()
    public String addHelloList() {
        greetings.add("hello");
        return "One nice 'Hello' has been added to the List";
    }

    @GetMapping ("/list")
    public List<String> getAllGreetings() {
        return greetings;
    }

    @DeleteMapping("/list")
    public void clearAllGreetings() {
        greetings.clear();
        System.out.println("List of greetings has been cleared.");
    }

}
