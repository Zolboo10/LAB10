package com.example.sprint10.entity;
import jakarta.persistence.*;
@Entity
public class User {
 @Id @GeneratedValue
 private Long id;
 private String username;
 private String password;
}