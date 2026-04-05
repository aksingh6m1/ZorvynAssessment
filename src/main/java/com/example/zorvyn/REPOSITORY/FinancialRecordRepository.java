package com.example.zorvyn.REPOSITORY;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.zorvyn.ENTITY.FinancialRecord;
import com.example.zorvyn.ENUMS.RecordType;

import java.time.LocalDate;
import java.util.List;

public interface FinancialRecordRepository extends JpaRepository<FinancialRecord, Long> {

    List<FinancialRecord> findByType(RecordType type);

    List<FinancialRecord> findByCategory(String category);

     List<FinancialRecord> findByDateBetween(LocalDate start, LocalDate end);

    List<FinancialRecord> findByTypeAndCategory(RecordType type, String category);
}

