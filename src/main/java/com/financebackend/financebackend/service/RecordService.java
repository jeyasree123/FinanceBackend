package com.financebackend.financebackend.service;

import com.financebackend.financebackend.entity.FinancialRecord;
import com.financebackend.financebackend.repository.RecordRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class RecordService {
    private final RecordRepository repo;

    public FinancialRecord create(FinancialRecord financialRecord) {
        return repo.save(financialRecord);
    }

    public List<FinancialRecord> getAll() {
        return repo.findAll();
    }

    public void delete(Long id) {
        repo.deleteById(id);
    }

    public double totalIncome() {
        return repo.findByType("INCOME")
                .stream().mapToDouble(FinancialRecord::getAmount).sum();
    }

    public double totalExpense() {
        return repo.findByType("EXPENSE")
                .stream().mapToDouble(FinancialRecord::getAmount).sum();
    }
}


