package com.financebackend.financebackend.dto;

import lombok.Data;
import java.time.LocalDate;

@Data
public class RecordRequestDTO {
    private Double amount;
    private String type;
    private String category;
    private LocalDate date;
    private String notes;
}