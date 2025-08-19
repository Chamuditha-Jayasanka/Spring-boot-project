package com.project1.pos.service;

import com.project1.pos.dto.CustomerDTO;
import com.project1.pos.dto.request.CustomerUpdateDTO;

import java.util.List;

public interface CustomerService {
    public String saveCustomer(CustomerDTO customerDTO);
    String updateCustomer(CustomerUpdateDTO customerUpdateDTO);


    CustomerDTO getcustomerById(int customerId);

    List<CustomerDTO> getAllCustomers();

    String deleteCustomer(int customerId);

    List<CustomerDTO> getAllCustomersByActiveState(boolean activeState);
}
