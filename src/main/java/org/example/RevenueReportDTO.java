package org.example;

import lombok.*;

import java.math.BigDecimal;

@Getter
@AllArgsConstructor
public class RevenueReportDTO {

    private String gymName;
    private String currency;
    private BigDecimal amount;
}