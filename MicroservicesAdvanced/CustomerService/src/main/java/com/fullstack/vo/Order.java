package com.fullstack.vo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Order {

    private long orderId;

    private String orderDescription;

    private LocalDate orderDate;

    private String deliveryAddress;

}
