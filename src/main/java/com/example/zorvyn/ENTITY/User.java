package com.example.zorvyn.ENTITY;

import com.example.zorvyn.ENUMS.Role;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter
@Setter  
@NoArgsConstructor
@AllArgsConstructor
public class User {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  private String name;

  @Column(unique = true)
  private String email;

  private String password;

  @Enumerated(EnumType.STRING)
  private Role role;

  private boolean active = true;
}
