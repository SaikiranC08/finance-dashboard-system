package com.saikiran.financedashboard.dashboard.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class TrendResponse {
    private String month;
    private Double total;
}