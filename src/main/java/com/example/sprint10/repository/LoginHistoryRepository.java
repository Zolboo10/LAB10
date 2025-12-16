package com.example.sprint10.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import com.example.sprint10.entity.LoginHistory;
public interface LoginHistoryRepository extends JpaRepository<LoginHistory, Long>{}