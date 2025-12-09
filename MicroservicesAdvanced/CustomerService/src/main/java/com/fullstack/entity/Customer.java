package com.fullstack.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.validator.constraints.Range;

import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "CUSTOMERS")
public class Customer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long customerId;

    @Size(min = 2, message = "Customer name should at least be 2 characters")
    private String customerName;

    @NotBlank(message = "Address Should not be null empty or blank for shipment")
    private String customerAddress;

    @Range(min = 1000000000, max = 9999999999L, message = "Customer contact Number must be 10 digits")
    private long customerContactNumber;

    private LocalDate customerDOB;

    @Email(message = "Email Id Must be valid")
    private String customerEmailId;

    @Size(min = 4, message = "Password must at least be 4 characters")
    private String customerPassword;

    private long productId;

    private long orderId;

}
