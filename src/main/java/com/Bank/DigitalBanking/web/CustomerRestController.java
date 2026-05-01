package com.Bank.DigitalBanking.web;

import com.Bank.DigitalBanking.Entities.Customer;
import com.Bank.DigitalBanking.Service.BankAccountService;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@AllArgsConstructor
@Slf4j
public class CustomerRestController {
    private BankAccountService bankAccountService;

    @GetMapping("/customer")
    public List<Customer> CustomerList()
{
    return bankAccountService.listCustomer();
}
}
