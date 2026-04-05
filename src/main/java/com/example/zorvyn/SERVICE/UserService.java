package com.example.zorvyn.SERVICE;

import org.springframework.stereotype.Service;

import com.example.zorvyn.ENTITY.User;
import com.example.zorvyn.REPOSITORY.UserRepository;

import java.util.List;

@Service
public class UserService {

    private final UserRepository repo;

    public UserService(UserRepository repo) {
        this.repo = repo;
    }

    public User createUser(User user) {
        return repo.save(user);
    }

    public List<User> getAllUsers() {
        return repo.findAll();
    }

    public User updateStatus(Long id, boolean active) {
        User user = repo.findById(id).orElseThrow();
        user.setActive(active);
        return repo.save(user);
    }
}

