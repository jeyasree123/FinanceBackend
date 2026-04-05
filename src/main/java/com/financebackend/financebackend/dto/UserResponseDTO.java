package com.financebackend.financebackend.dto;

import lombok.Data;

@Data
public class UserResponseDTO {
    private Long id;
    private String username;
    private String role;
    private boolean active;
}