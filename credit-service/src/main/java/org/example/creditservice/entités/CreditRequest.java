package org.example.creditservice.entités;


import jakarta.persistence.*;
import lombok.*;

import org.example.creditservice.enums.CreditChannel;
import org.example.creditservice.enums.CreditStatus;
import org.example.creditservice.model.Client;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CreditRequest {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String reference;
    private BigDecimal amount;
    private Integer duration;
    @Enumerated(EnumType.STRING)
    private CreditStatus status;

    private String motif;//motif
    private LocalDateTime submissionDate;

    private LocalDateTime decisionDate;

    private String clientId;

    @Enumerated(EnumType.STRING)
    private CreditChannel channel;
    @Transient
    private Client client;
}
