package com.saikiran.financedashboard.dashboard.controller;

import com.saikiran.financedashboard.dashboard.dto.CategorySummary;
import com.saikiran.financedashboard.dashboard.dto.DashboardResponse;
import com.saikiran.financedashboard.dashboard.dto.TrendResponse;
import com.saikiran.financedashboard.dashboard.service.DashboardService;
import com.saikiran.financedashboard.finance.entity.FinancialRecord;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/dashboard")
@RequiredArgsConstructor
public class DashboardController {

    private final DashboardService service;

    //  All roles can view dashboard
    @PreAuthorize("hasAnyRole('ADMIN','ANALYST','VIEWER')")
    @GetMapping("/summary")
    public DashboardResponse getSummary() {
        return service.getSummary();
    }

    @GetMapping("/category-summary")
    @PreAuthorize("hasAnyRole('ADMIN','ANALYST','VIEWER')")
    public List<CategorySummary> getCategorySummary() {
        return service.getCategorySummary();
    }

    @GetMapping("/recent")
    public List<FinancialRecord> getRecent() {
        return service.getRecentActivity();
    }

    @GetMapping("/monthly-trends")
    public List<TrendResponse> getTrends() {
        return service.getMonthlyTrends();
    }

}