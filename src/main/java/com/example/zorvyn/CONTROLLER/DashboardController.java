package com.example.zorvyn.CONTROLLER;

import org.springframework.web.bind.annotation.*;

import com.example.zorvyn.SERVICE.DashboardService;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/dashboard")
public class DashboardController {

    private final DashboardService service;

    public DashboardController(DashboardService service) {
        this.service = service;
    }

    @GetMapping("/category")
    public Map<String, Double> categorySummary() {
        return service.getCategorySummary();
    }

    @GetMapping("/summary")
    public Map<String, Double> summary() {
        Map<String, Double> data = new HashMap<>();
        data.put("totalIncome", service.getTotalIncome());
        data.put("totalExpense", service.getTotalExpense());
        data.put("netBalance", service.getNetBalance());
        return data;
    }
}
