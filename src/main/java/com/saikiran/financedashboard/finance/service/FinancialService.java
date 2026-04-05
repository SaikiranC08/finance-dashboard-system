package com.saikiran.financedashboard.finance.service;

import com.saikiran.financedashboard.finance.entity.FinancialRecord;
import com.saikiran.financedashboard.finance.repository.FinancialRecordRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class FinancialService {

    private final FinancialRecordRepository repository;

    public FinancialService(FinancialRecordRepository repository) {
        this.repository = repository;
    }

    public FinancialRecord create(FinancialRecord record) {
        return repository.save(record);
    }


    public Page<FinancialRecord> getAll(Pageable pageable) {
        return repository.findAll(pageable);
    }

    public List<FinancialRecord> getAll() {
        return repository.findAll();
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }


    public List<FinancialRecord> filter(
            String type,
            String category,
            LocalDate startDate,
            LocalDate endDate
    ) {

        if (type != null && category != null) {
            return repository.findByTypeAndCategory(
                    FinancialRecord.Type.valueOf(type),
                    category
            );
        }

        if (type != null) {
            return repository.findByType(
                    FinancialRecord.Type.valueOf(type)
            );
        }

        if (category != null) {
            return repository.findByCategory(category);
        }

        if (startDate != null && endDate != null) {
            return repository.findByDateBetween(startDate, endDate);
        }

        return repository.findAll();
    }


    public FinancialRecord update(Long id, FinancialRecord updatedRecord) {

        FinancialRecord existing = repository.findById(id)
                                             .orElseThrow(() -> new RuntimeException("Record not found"));

        if (updatedRecord.getAmount() != null && updatedRecord.getAmount() <= 0) {
            throw new RuntimeException("Amount must be positive");
        }



        if (updatedRecord.getAmount() != null) {
            existing.setAmount(updatedRecord.getAmount());
        }

        if (updatedRecord.getType() != null) {
            existing.setType(updatedRecord.getType());
        }

        if (updatedRecord.getCategory() != null) {
            existing.setCategory(updatedRecord.getCategory());
        }

        if (updatedRecord.getDate() != null) {
            existing.setDate(updatedRecord.getDate());
        }

        if (updatedRecord.getNote() != null) {
            existing.setNote(updatedRecord.getNote());
        }

        return repository.save(existing);
    }

}