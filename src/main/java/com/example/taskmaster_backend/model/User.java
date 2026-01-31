package com.example.taskmaster_backend.model;

import com.example.taskmaster_backend.enums.Role;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "users") // "User" is a reserved keyword in SQL, so we use "users"
@Data // Lombok: Generates getters, setters, toString
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String email;

    @Column(nullable = false)
    private String password; // Will be hashed later

    @Column(nullable = false)
    private String fullName;

    @Enumerated(EnumType.STRING)
    private Role role;
}