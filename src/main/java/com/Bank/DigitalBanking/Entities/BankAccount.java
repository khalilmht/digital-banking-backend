package com.Bank.DigitalBanking.Entities;
import com.Bank.DigitalBanking.Enumes.AccountStatus;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;
import java.util.List;

@Entity
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
@DiscriminatorColumn(name = "Type",length = 4)
@AllArgsConstructor @NoArgsConstructor @Data
public  class BankAccount {
@Id
    private String id;
    private Date CreatedAt;
    private double balance;
    @Enumerated(EnumType.STRING)
   private AccountStatus status ;
    @ManyToOne(fetch = FetchType.LAZY)
    private Customer customer;
    @OneToMany(mappedBy = "bankAccount")
    private List<Operation> operations;
}
