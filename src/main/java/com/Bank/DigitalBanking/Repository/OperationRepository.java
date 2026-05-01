package com.Bank.DigitalBanking.Repository;

import com.Bank.DigitalBanking.Entities.Operation;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OperationRepository extends JpaRepository<Operation,Long> {
}
