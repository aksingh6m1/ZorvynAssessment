package com.example.zorvyn.REPOSITORY;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.zorvyn.ENTITY.User;

public interface UserRepository extends JpaRepository<User, Long> {
}
