package com.financebackend.financebackend.service;

import com.financebackend.financebackend.entity.User;
import com.financebackend.financebackend.repository.UserRepository;
import org.springframework.stereotype.Service;
import lombok.RequiredArgsConstructor;
import java.util.*;


@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepository repo;

    public User create(User user) {
        return repo.save(user);
    }

    public List<User> getAll() {
        return repo.findAll();
    }
}
