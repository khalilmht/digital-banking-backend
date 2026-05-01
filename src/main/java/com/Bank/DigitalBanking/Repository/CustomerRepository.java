package com.Bank.DigitalBanking.Repository;

import com.Bank.DigitalBanking.Entities.Customer;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CustomerRepository extends JpaRepository<Customer,Long> {
}
