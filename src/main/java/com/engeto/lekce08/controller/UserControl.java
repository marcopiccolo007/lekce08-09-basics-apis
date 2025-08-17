package com.engeto.lekce08.controller;

import com.engeto.lekce08.model.User;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.ArrayList;
import java.util.List;

public class UserControl {
    // zalozit uzivatele -- POST https://localhost:8080/api/users
    // uzivatel bude mit - username, password, email, phone, isActive, role
    // ulozit do seznamu

    List<User> userInApp = new ArrayList<>();

    // vytvoreni uzivatele -- POST https://localhost:8080/api/users
    // telo pozadavku bude obsahovat JSON objekt s informacemi o uzivateli
    @PostMapping("/api/users")
        public void createUser(@RequestBody User newUser) {
            this.userInApp.add(newUser);
            System.out.println("User " + newUser.getUsername() + " has been created.");
    }

    //ziskani vsech uzivatelu -- GET https://localhost:8080/api/users
    @GetMapping("/api/users")
    public List<User> getAllUsers() {
        return userInApp;
    }

}
