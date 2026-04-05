package com.example.zorvyn.CONTROLLER;

import org.springframework.web.bind.annotation.*;

import com.example.zorvyn.ENTITY.User;
import com.example.zorvyn.SERVICE.UserService;

import java.util.List;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserService service;

    public UserController(UserService service) {
        this.service = service;
    }

    @PostMapping
    public User create(@RequestBody User user) {
        return service.createUser(user);
    }

    @GetMapping
    public List<User> getAll() {
        return service.getAllUsers();
    }

    @PatchMapping("/{id}")
    public User updateStatus(@PathVariable Long id, @RequestParam boolean active) {
        return service.updateStatus(id, active);
    }
}

