package com.fullstack.repository;

import com.fullstack.entity.Customer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CustomerRepository extends JpaRepository<Customer, Long> {

    //custom methods

    Customer findByCustomerEmailIdAndCustomerPassword(String customerEmailId, String customerPassword);

    List<Customer> findByCustomerName(String custName);

    //
     ///
    //
     // JPQL etc
    //
    //


}
