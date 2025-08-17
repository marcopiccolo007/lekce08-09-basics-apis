package com.engeto.lekce08.controller;

import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@RestController
@RequestMapping("localUsers")
public class LocalUserController {

    List<String> users = new ArrayList<>(Arrays.asList("Marek", "Petr", "Frantisek", "Jana"));

    @GetMapping
    public List<String> getAllUsers() {
        return users;
    }

    @PutMapping("/{username}")
    public String addUser(@PathVariable String username) {
        users.add(username);
        return " User " + username + " was added.";
    }

    @DeleteMapping("/{username}")
    public String deleteUser(@PathVariable String username) {
        if (users.remove(username)) {
            return "User " + username + " was deleted.";
        } else {
            return "User " + username + " not found.";
        }
    }

    @DeleteMapping
    public String clearUsers() {
        users.clear();
        return "All users have been cleared.";
    }

}
