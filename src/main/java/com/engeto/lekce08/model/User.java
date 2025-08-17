package com.engeto.lekce08.model;

import lombok.AllArgsConstructor;
import lombok.Data;
// Lombok is a library that helps to reduce boilerplate code in Java
// It generates getters, setters, toString, equals, and hashCode methods automatically
@Data
@AllArgsConstructor
// Lombok will generate getters, setters, toString, equals, and hashCode methods automatically
public class User {

    private String username;
    private String password;
    private String email;
    private String phone;
    private boolean isActive;
    private Role role;

}
