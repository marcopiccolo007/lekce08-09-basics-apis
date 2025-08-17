package com.engeto.lekce08.controller;

import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
public class QueryController {

    List<String> userNames = new ArrayList<>();

    @GetMapping("users")
    public List<String> getAllUserNames() {
        return userNames;
    }

    @PostMapping("users/{name}")
    public String addUserToList(
        @PathVariable( "name") String userName,
        @RequestParam(value = "surname", required = false, defaultValue = "Nowak") String userSurname
    )  {
        this.userNames.add(userName + " " + userSurname);
        return "User " + userName + " " + userSurname + " has been added to the list.";
    }


}
