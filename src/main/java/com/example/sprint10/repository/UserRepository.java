package com.example.sprint10.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import com.example.sprint10.entity.User;
public interface UserRepository extends JpaRepository<User, Long>{}