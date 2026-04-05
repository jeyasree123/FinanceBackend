package com.financebackend.financebackend.controller;

import com.financebackend.financebackend.dto.UserRequestDTO;
import com.financebackend.financebackend.dto.UserResponseDTO;
import com.financebackend.financebackend.entity.User;
import com.financebackend.financebackend.service.UserService;
import com.financebackend.financebackend.util.MapperUtil;
import org.springframework.web.bind.annotation.*;
import lombok.RequiredArgsConstructor;
import java.util.*;


@RestController
@RequestMapping("/users")
@RequiredArgsConstructor
public class UserController {
    private final UserService service;

    @PostMapping
    public UserResponseDTO create(@RequestBody UserRequestDTO dto) {
        User user = MapperUtil.toEntity(dto);
        return MapperUtil.toDTO(service.create(user));
    }

    @GetMapping
    public List<UserResponseDTO> getAll() {
        return service.getAll()
                .stream().map(MapperUtil::toDTO).toList();
    }
}
