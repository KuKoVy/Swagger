package org.example.swaggerproject.controller;



import org.example.swaggerproject.model.User;
import org.example.swaggerproject.service.UserServiceImp;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
public class UserController {

    private final UserServiceImp userServiceImp;

    public UserController(UserServiceImp userServiceImp) {
        this.userServiceImp = userServiceImp;
    }

    @PostMapping("/create")
    public void createUser(@RequestBody User user) {
        userServiceImp.addUser(user);
    }

    @PutMapping("/update")
    public void updateUser(@RequestBody User user) {
        userServiceImp.updateUser(user);
    }

    @DeleteMapping("/delete")
    public void deleteUser(@RequestParam int id) {
        userServiceImp.removeUser(id);
    }

    @GetMapping("/allUsers")
    public List<User> getUsers() {
        return userServiceImp.allUsers();
    }

    @GetMapping("/getUsers")
    public User getUsers(int id) throws InterruptedException {
        return userServiceImp.findUserById(id);
    }
}
