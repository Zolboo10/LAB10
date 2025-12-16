package com.example.sprint10.entity;
import jakarta.persistence.*;
import java.time.LocalDateTime;
@Entity
public class LoginHistory {
 @Id @GeneratedValue
 private Long id;
 private String username;
 private LocalDateTime loginTime;
}