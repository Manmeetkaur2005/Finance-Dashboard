package com.finance.dashboard_backend.controller;

import com.finance.dashboard_backend.model.FinancialRecord;
import com.finance.dashboard_backend.service.FinancialRecordService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/finance")
@CrossOrigin("*")
public class FinancialRecordController {

    @Autowired
    private FinancialRecordService service;

    @PostMapping("/add")
    public ResponseEntity<?> add(@RequestBody FinancialRecord record, @RequestParam String role) {
        if ("VIEWER".equalsIgnoreCase(role)) {
            return ResponseEntity.status(403).body("Error: Viewers cannot add records!");
        }
        return ResponseEntity.ok(service.saveRecord(record));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id, @RequestParam String role) {
        if (!"ADMIN".equalsIgnoreCase(role)) {
            return ResponseEntity.status(403).body("Error: Only Admins can delete records!");
        }
        service.deleteRecord(id);
        return ResponseEntity.ok("Deleted successfully");
    }

    @GetMapping("/all")
    public List<FinancialRecord> list() {
        return service.getAll();
    }

    @GetMapping("/balance")
    public Double balance() {
        return service.getNetBalance();
    }

    @GetMapping("/categories")
    public Map<String, Double> getCategories() {
        return service.getCategoryTotals();
    }
}