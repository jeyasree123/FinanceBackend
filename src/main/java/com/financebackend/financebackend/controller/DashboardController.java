package com.financebackend.financebackend.controller;

import com.financebackend.financebackend.service.RecordService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/dashboard")
@RequiredArgsConstructor
public class DashboardController {
    private final RecordService service;

    @GetMapping
    public Map<String, Double> summary() {
        double income = service.totalIncome();
        double expense = service.totalExpense();

        Map<String, Double> map = new HashMap<>();
        map.put("totalIncome", income);
        map.put("totalExpense", expense);
        map.put("netBalance", income - expense);

        return map;
    }
}