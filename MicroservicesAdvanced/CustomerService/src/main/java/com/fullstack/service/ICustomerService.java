package com.fullstack.service;

import com.fullstack.entity.Customer;
import com.fullstack.vo.ResponseVO;

import java.util.List;
import java.util.Optional;

public interface ICustomerService {

    Customer save(Customer customer);

    //Optional<Customer> findByCustomerId(long customerId);
    ResponseVO findById(long customerId);

    boolean signIn(String cutomerEmailId, String customerPassword);

    List<Customer> findAll();

    Customer update(Long customerId, Customer customer);

    Customer changeAddress(long customerId, String customerAddress);

    void deleteById(long customerId);

    List<Customer> findByName(String customerName);
}
