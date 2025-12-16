package com.example.sprint10.service;
import org.springframework.stereotype.Service;
@Service
public class AuthService {
 public boolean login(String u, String p){
  return "admin".equals(u) && "admin".equals(p);
 }
}