package com.example.zorvyn.SERVICE;

import org.springframework.stereotype.Service;

import com.example.zorvyn.ENTITY.FinancialRecord;
import com.example.zorvyn.ENUMS.RecordType;
import com.example.zorvyn.REPOSITORY.FinancialRecordRepository;

import java.time.LocalDate;
import java.util.List;

@Service
public class RecordService {

    private final FinancialRecordRepository repo;

    public RecordService(FinancialRecordRepository repo) {
        this.repo = repo;
    }

    public FinancialRecord create(FinancialRecord record) {
        return repo.save(record);
    }

    public List<FinancialRecord> getAll() {
        return repo.findAll();
    }

    public List<FinancialRecord> filterRecords(RecordType type, String category) {

    if (type != null && category != null) {
        return repo.findByTypeAndCategory(type, category);
    } else if (type != null) {
        return repo.findByType(type);
    } else if (category != null) {
        return repo.findByCategory(category);
    } else {
        return repo.findAll();
    }
}


    public FinancialRecord update(Long id, FinancialRecord newData) {
        FinancialRecord record = repo.findById(id).orElseThrow();

        record.setAmount(newData.getAmount());
        record.setCategory(newData.getCategory());
        record.setType(newData.getType());
        record.setDate(newData.getDate());

        return repo.save(record);
    }

    public void delete(Long id) {
        repo.deleteById(id);
    }

    public List<FinancialRecord> findByDateBetween(LocalDate start, LocalDate end) {
      // TODO Auto-generated method stub
      throw new UnsupportedOperationException("Unimplemented method 'findByDateBetween'");
    }
}

