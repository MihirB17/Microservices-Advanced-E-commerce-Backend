package com.fullstack.vo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Product {

    private long prodId;

    private String productName;

    private String productDescription;

    private double productPrice;

    private LocalDate productLaunchDate;


}
