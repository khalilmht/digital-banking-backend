package com.Bank.DigitalBanking.Service;

import com.Bank.DigitalBanking.Entities.BankAccount;
import com.Bank.DigitalBanking.Entities.CurrentAccount;
import com.Bank.DigitalBanking.Entities.Customer;
import com.Bank.DigitalBanking.Entities.SavingAccount;
import com.Bank.DigitalBanking.Exceptions.BalanceNotSufficentException;
import com.Bank.DigitalBanking.Exceptions.BankAccountNotFoundException;
import com.Bank.DigitalBanking.Exceptions.CustomerNotFoundException;

import java.util.List;

public interface BankAccountService {
      Customer saveCustomer(Customer customer);
    CurrentAccount saveCurrentBankAccount(double initialBalance, double overDraft, Long customerId) throws CustomerNotFoundException;
    SavingAccount saveSavingBankAccount(double initialBalance, double interestRate, Long customerId) throws CustomerNotFoundException;
    List<Customer> listCustomer();
    BankAccount getBankAccount(String accountId) throws BankAccountNotFoundException;
    void debit(String accountId,double amount,String description) throws BankAccountNotFoundException, BalanceNotSufficentException;
    void credit(String accountId,double amount,String description) throws BankAccountNotFoundException;
    void transfer(String accountIdSource,String accountIdDestination,double amount) throws BankAccountNotFoundException, BalanceNotSufficentException;

}
