package org.example.swaggerproject.service;

import lombok.AllArgsConstructor;
import org.example.swaggerproject.model.User;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

import static java.awt.Color.red;

@Service
@AllArgsConstructor

public class UserServiceImp {
    List<User> users;

    public UserServiceImp() {
        this.users = new ArrayList<>();
    }

    public void addUser(User user) {
        this.users.add(user);
    }

    public void removeUser(int id) {
        if(!users.isEmpty()){
            System.out.println(users.get(id));
        this.users.remove(id);
        }

    }
    public void updateUser(User user) {
        this.users.add(user);
    }

    public List<User> allUsers() {
        return this.users;
    }

    @Cacheable(value  = "user",key = "#id")
    public User findUserById(int id) throws InterruptedException {
        Thread.sleep(5000);
        System.out.println(users);
        return users.get(id);
    }

}
