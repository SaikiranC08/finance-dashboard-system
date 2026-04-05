package com.saikiran.financedashboard.auth.requestdto;

import lombok.Data;

@Data
public class RefreshRequest {
    private String refreshToken;
}