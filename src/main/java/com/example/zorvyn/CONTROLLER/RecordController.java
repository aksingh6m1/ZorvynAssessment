package com.example.zorvyn.CONTROLLER;

import org.springframework.web.bind.annotation.*;

import com.example.zorvyn.ENTITY.FinancialRecord;
import com.example.zorvyn.ENUMS.RecordType;
import com.example.zorvyn.SERVICE.RecordService;

import java.util.List;

@RestController
@RequestMapping("/api/records")
public class RecordController {

    private final RecordService service;

    public RecordController(RecordService service) {
        this.service = service;
    }

    @PostMapping
    public FinancialRecord create(@RequestBody FinancialRecord record) {
        return service.create(record);
    }

    @GetMapping("/filter")
    public List<FinancialRecord> filter(
            @RequestParam(required = false) RecordType type,
            @RequestParam(required = false) String category) {

        return service.filterRecords(type, category);
    }

    @GetMapping
    public List<FinancialRecord> getAll() {
        return service.getAll();
    }

    @PutMapping("/{id}")
    public FinancialRecord update(@PathVariable Long id, @RequestBody FinancialRecord record) {
        return service.update(id, record);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}
