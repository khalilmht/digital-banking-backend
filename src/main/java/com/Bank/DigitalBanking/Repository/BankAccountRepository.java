package com.Bank.DigitalBanking.Repository;

import com.Bank.DigitalBanking.Entities.BankAccount;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BankAccountRepository extends JpaRepository<BankAccount,String> {
}
