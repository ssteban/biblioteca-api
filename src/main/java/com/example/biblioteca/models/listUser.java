package com.example.biblioteca.models;


import java.util.ArrayList;
import java.util.List;


public class listUser {
    private List<User> users = new ArrayList<>();

    public void agregarUser(User user) {
        users.add(user);
    }

    public List<User> getUsers() {
        return users;
    }
}