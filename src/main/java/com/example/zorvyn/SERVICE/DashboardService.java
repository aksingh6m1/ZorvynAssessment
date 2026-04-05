package com.example.zorvyn.SERVICE;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Service;

import com.example.zorvyn.ENTITY.FinancialRecord;
import com.example.zorvyn.ENUMS.RecordType;
import com.example.zorvyn.REPOSITORY.FinancialRecordRepository;


@Service
public class DashboardService {

    private final FinancialRecordRepository repo;

    public DashboardService(FinancialRecordRepository repo) {
        this.repo = repo;
    }

    public double getTotalIncome() {
        return repo.findByType(RecordType.INCOME)
                .stream().mapToDouble(FinancialRecord::getAmount).sum();
    }

    public double getTotalExpense() {
        return repo.findByType(RecordType.EXPENSE)
                .stream().mapToDouble(FinancialRecord::getAmount).sum();
    }

    public double getNetBalance() {
        return getTotalIncome() - getTotalExpense();
    }
    public Map<String, Double> getCategorySummary() {

    List<FinancialRecord> records = repo.findAll();

    Map<String, Double> result = new HashMap<>();

    for (FinancialRecord r : records) {
        result.put(
            r.getCategory(),
            result.getOrDefault(r.getCategory(), 0.0) + r.getAmount()
        );
    }

    return result;
}

}

