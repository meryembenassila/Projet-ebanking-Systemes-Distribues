package org.example.creditservice.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class CreditRequestToolResponse {

    private String reference;
    private String status;
    private BigDecimal amount;
    private Integer duration;
    private String message;
}