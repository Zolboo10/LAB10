package com.example.sprint10.controller;
import org.springframework.web.bind.annotation.*;
@RestController
public class AuthController {
 @GetMapping("/guest")
 public String guest(){
  return "Guest access granted";
 }
}