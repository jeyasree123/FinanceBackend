package com.financebackend.financebackend.dto;

import lombok.Data;

@Data
public class UserRequestDTO {
    private String username;
    private String role;
    private boolean active;
}
