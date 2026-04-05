package com.saikiran.financedashboard.finance.repository;

import com.saikiran.financedashboard.finance.entity.FinancialRecord;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;

public interface FinancialRecordRepository
        extends JpaRepository<FinancialRecord, Long> {

    List<FinancialRecord> findByType(FinancialRecord.Type type);

    List<FinancialRecord> findByCategory(String category);

    List<FinancialRecord> findByTypeAndCategory(
            FinancialRecord.Type type,
            String category
    );

    List<FinancialRecord> findByDateBetween(
            LocalDate start,
            LocalDate end
    );

    List<FinancialRecord> findTop5ByOrderByDateDesc();
}