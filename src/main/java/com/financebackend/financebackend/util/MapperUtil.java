package com.financebackend.financebackend.util;


import com.financebackend.financebackend.dto.RecordRequestDTO;
import com.financebackend.financebackend.dto.RecordResponseDTO;
import com.financebackend.financebackend.dto.UserRequestDTO;
import com.financebackend.financebackend.dto.UserResponseDTO;
import com.financebackend.financebackend.entity.FinancialRecord;
import com.financebackend.financebackend.entity.Role;
import com.financebackend.financebackend.entity.User;

public class MapperUtil {

    public static User toEntity(UserRequestDTO dto) {
        User user = new User();
        user.setUsername(dto.getUsername());
        user.setRole(Role.valueOf(dto.getRole()));
        user.setActive(dto.isActive());
        return user;
    }

    public static UserResponseDTO toDTO(User user) {
        UserResponseDTO dto = new UserResponseDTO();
        dto.setId(user.getId());
        dto.setUsername(user.getUsername());
        dto.setRole(user.getRole().name());
        dto.setActive(user.isActive());
        return dto;
    }

    public static FinancialRecord toEntity(RecordRequestDTO dto) {
        FinancialRecord r = new FinancialRecord();
        r.setAmount(dto.getAmount());
        r.setType(dto.getType());
        r.setCategory(dto.getCategory());
        r.setDate(dto.getDate());
        r.setNotes(dto.getNotes());
        return r;
    }

    public static RecordResponseDTO toDTO(FinancialRecord r) {
        RecordResponseDTO dto = new RecordResponseDTO();
        dto.setId(r.getId());
        dto.setAmount(r.getAmount());
        dto.setType(r.getType());
        dto.setCategory(r.getCategory());
        dto.setDate(r.getDate());
        dto.setNotes(r.getNotes());
        return dto;
    }
}