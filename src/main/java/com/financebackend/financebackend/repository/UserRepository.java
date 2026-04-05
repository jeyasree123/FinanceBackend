package com.financebackend.financebackend.repository;

import com.financebackend.financebackend.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {}
