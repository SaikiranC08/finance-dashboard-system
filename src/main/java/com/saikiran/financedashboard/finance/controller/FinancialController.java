package com.saikiran.financedashboard.finance.controller;

import com.saikiran.financedashboard.finance.entity.FinancialRecord;
import com.saikiran.financedashboard.finance.service.FinancialService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/records")
public class FinancialController {

    private final FinancialService service;

    public FinancialController(FinancialService service) {
        this.service = service;
    }

    // Create → ADMIN only
    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping
    public FinancialRecord create(@Valid @RequestBody FinancialRecord record) {
        return service.create(record);
    }

    //  Read → ADMIN + ANALYST
    @PreAuthorize("hasAnyRole('ADMIN','ANALYST')")
    @GetMapping
    public Page<FinancialRecord> getAll(Pageable pageable) {
        return service.getAll(pageable);
    }

    //  Delete → ADMIN only
    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }

    @PreAuthorize("hasAnyRole('ADMIN','ANALYST')")
    @GetMapping("/filter")
    public List<FinancialRecord> filter(
            @RequestParam(required = false) String type,
            @RequestParam(required = false) String category,
            @RequestParam(required = false) LocalDate startDate,
            @RequestParam(required = false) LocalDate endDate
    ) {
        return service.filter(type, category, startDate, endDate);
    }

    @PatchMapping("/{id}")
    public FinancialRecord update(
            @PathVariable Long id,
            @RequestBody FinancialRecord record
    ) {
        return service.update(id, record);
    }
}