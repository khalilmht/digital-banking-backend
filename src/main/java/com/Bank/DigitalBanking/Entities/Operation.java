package com.Bank.DigitalBanking.Entities;

import com.Bank.DigitalBanking.Enumes.OperationType;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;
@Entity
@AllArgsConstructor @NoArgsConstructor @Data
public class Operation {
@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Date opreationDate;
    private double amount;
    @Enumerated(EnumType.STRING)
    private OperationType operationType;
    @ManyToOne(fetch = FetchType.LAZY)
    private BankAccount bankAccount;
    private String description;
}
