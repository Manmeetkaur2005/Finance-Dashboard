package com.finance.dashboard_backend.service;

import com.finance.dashboard_backend.model.FinancialRecord;
import com.finance.dashboard_backend.repository.FinancialRecordRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class FinancialRecordService {

    @Autowired
    private FinancialRecordRepository repository;

    public FinancialRecord saveRecord(FinancialRecord record) {
        return repository.save(record);
    }

    public List<FinancialRecord> getAll() {
        return repository.findAll();
    }

    public Double getNetBalance() {
        return repository.findAll().stream()
                .filter(r -> r.getAmount() != null && r.getType() != null)
                .mapToDouble(r -> "INCOME".equalsIgnoreCase(r.getType()) ? r.getAmount() : -r.getAmount())
                .sum();
    }

    // Requirement #3: Category wise totals
    public Map<String, Double> getCategoryTotals() {
        return repository.findAll().stream()
                .filter(r -> r.getCategory() != null && r.getAmount() != null)
                .collect(Collectors.groupingBy(
                        FinancialRecord::getCategory,
                        Collectors.summingDouble(FinancialRecord::getAmount)
                ));
    }

    public void deleteRecord(Long id) {
        repository.deleteById(id);
    }
}