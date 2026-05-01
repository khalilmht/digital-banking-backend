package com.Bank.DigitalBanking;

import com.Bank.DigitalBanking.Entities.*;
import com.Bank.DigitalBanking.Enumes.AccountStatus;
import com.Bank.DigitalBanking.Enumes.OperationType;
import com.Bank.DigitalBanking.Repository.BankAccountRepository;
import com.Bank.DigitalBanking.Repository.CustomerRepository;
import com.Bank.DigitalBanking.Repository.OperationRepository;
import jakarta.persistence.FetchType;
import jakarta.persistence.ManyToOne;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.util.Date;
import java.util.UUID;
import java.util.stream.Stream;

@SpringBootApplication
public class DigitalBankingApplication {

	public static void main(String[] args) {
		SpringApplication.run(DigitalBankingApplication.class, args);
	}
	@Bean
	CommandLineRunner start(CustomerRepository customerRepository,
							BankAccountRepository bankAccountRepository,
							OperationRepository operationRepository){

		return args -> {
			Stream.of("Hassan", "Aicha", "khalil").forEach(name -> {
				Customer customer = new Customer();
				customer.setName(name);
				customer.setEmail(name + "@gmail.com");
				customerRepository.save(customer);
			});

			customerRepository.findAll().forEach(customer -> {
				CurrentAccount currentAccount = new CurrentAccount();
				currentAccount.setId(UUID.randomUUID().toString());
				currentAccount.setBalance(Math.random() * 90000);
				currentAccount.setCreatedAt(new Date());
				currentAccount.setStatus(AccountStatus.SUSPENDED);
				currentAccount.setCustomer(customer);
				currentAccount.setOverDraft(9000);
				bankAccountRepository.save(currentAccount);

				SavingAccount savingAccount = new SavingAccount();
				savingAccount.setId(UUID.randomUUID().toString());
				savingAccount.setBalance(Math.random() * 90000);
				savingAccount.setCreatedAt(new Date());
				savingAccount.setStatus(AccountStatus.CREATED);
				savingAccount.setCustomer(customer);
				savingAccount.setInterestRate(9000);
				bankAccountRepository.save(savingAccount);

			});
			bankAccountRepository.findAll().forEach(bankAccount -> {
						for (int i = 0; i < 10; i++) {
							Operation operation = new Operation();
							operation.setOpreationDate(new Date());
							operation.setAmount(Math.random() * 1000);
							operation.setOperationType(Math.random() > 0.5 ? OperationType.DEBIT : OperationType.CREDIT);
							operation.setBankAccount(bankAccount);
							operationRepository.save(operation);
						}
					}


			);
			BankAccount bankAccount =
					bankAccountRepository.findById("1e3c5efb-e2f5-490c-9026-689441116809").orElse(null);
			if (bankAccount != null) {
				System.out.println("*********************");
				System.out.println(bankAccount.getId());
				System.out.println(bankAccount.getBalance());
				System.out.println(bankAccount.getStatus());
				System.out.println(bankAccount.getCreatedAt());
				System.out.println(bankAccount.getCustomer().getName());
				System.out.println(bankAccount.getClass().getSimpleName());
				if (bankAccount instanceof CurrentAccount) {
					System.out.println("OverDraft=>" + ((CurrentAccount) bankAccount).getOverDraft());

				} else if (bankAccount instanceof SavingAccount) {
					System.out.println("Rate=>" + ((SavingAccount) ((SavingAccount) bankAccount)).getInterestRate());

				}
				bankAccount.getOperations().forEach(operation -> {
					System.out.println("==========================");
					System.out.println(operation.getOperationType());
					System.out.println(operation.getAmount());
					System.out.println(operation.getOpreationDate());

				});
			}};

	}
}