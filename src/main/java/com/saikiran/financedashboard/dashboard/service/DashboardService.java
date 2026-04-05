package com.saikiran.financedashboard.dashboard.service;

import com.saikiran.financedashboard.dashboard.dto.CategorySummary;
import com.saikiran.financedashboard.dashboard.dto.DashboardResponse;
import com.saikiran.financedashboard.dashboard.dto.TrendResponse;
import com.saikiran.financedashboard.finance.entity.FinancialRecord;
import com.saikiran.financedashboard.finance.repository.FinancialRecordRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class DashboardService {

    private final FinancialRecordRepository repository;

    public DashboardResponse getSummary() {

        List<FinancialRecord> records = repository.findAll();

        double totalIncome = records.stream()
                                    .filter(r -> r.getType() == FinancialRecord.Type.INCOME)
                                    .mapToDouble(FinancialRecord::getAmount)
                                    .sum();

        double totalExpense = records.stream()
                                     .filter(r -> r.getType() == FinancialRecord.Type.EXPENSE)
                                     .mapToDouble(FinancialRecord::getAmount)
                                     .sum();

        double balance = totalIncome - totalExpense;

        return new DashboardResponse(totalIncome, totalExpense, balance);
    }



    public List<CategorySummary> getCategorySummary() {

        List<FinancialRecord> records = repository.findAll();

        Map<String, Double> map = records.stream()
                                         .collect(Collectors.groupingBy(
                                                 FinancialRecord::getCategory,
                                                 Collectors.summingDouble(FinancialRecord::getAmount)
                                         ));

        return map.entrySet().stream()
                  .map(e -> new CategorySummary(e.getKey(), e.getValue()))
                  .toList();
    }


    public List<FinancialRecord> getRecentActivity() {
        return repository.findTop5ByOrderByDateDesc();
    }

    public List<TrendResponse> getMonthlyTrends() {

        List<FinancialRecord> records = repository.findAll();

        Map<String, Double> map = records.stream()
                                         .collect(Collectors.groupingBy(
                                                 r -> r.getDate().getMonth().toString(),
                                                 Collectors.summingDouble(FinancialRecord::getAmount)
                                         ));

        return map.entrySet().stream()
                  .map(e -> new TrendResponse(e.getKey(), e.getValue()))
                  .toList();
    }



}