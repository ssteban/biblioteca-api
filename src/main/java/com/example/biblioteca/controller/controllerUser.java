package com.example.biblioteca.controller;

import com.example.biblioteca.models.User;
import com.example.biblioteca.models.listUser;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/users")
public class controllerUser {

    private final listUser userList;

    @Autowired
    public controllerUser(listUser userList) {
        this.userList = userList;
    }

    @GetMapping("/get-all-users")
    public List<User> getUsers() {
        return userList.getUsers();
    }
}