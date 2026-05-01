package com.Bank.DigitalBanking.mappers;

import com.Bank.DigitalBanking.DTOS.CustomerDTO;
import com.Bank.DigitalBanking.Entities.Customer;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

@Service
public class BankAccountMapperImpl {
    public CustomerDTO fromCustomer(Customer customer)
    {
    CustomerDTO customerDTO=new CustomerDTO();
        BeanUtils.copyProperties(customer,customerDTO);
//         customerDTO.setId(customer.getId());
//         customerDTO.setName(customer.getName());
//         customerDTO.setEmail(customer.getEmail());
      return customerDTO;
    }
    public Customer fromCustomerDTO(CustomerDTO customerDTO)
    {
        return null;
    }
}
