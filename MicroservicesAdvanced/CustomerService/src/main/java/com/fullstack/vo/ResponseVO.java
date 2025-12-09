package com.fullstack.vo;

import com.fullstack.entity.Customer;
import com.fullstack.service.CustomerService;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ResponseVO {

    private Customer customer;

    private Product product;

    private Order order;

}
