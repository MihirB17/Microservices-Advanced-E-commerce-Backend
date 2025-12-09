package com.fullstack.controller;

import com.fullstack.entity.Customer;
import com.fullstack.service.CustomerService;
import com.fullstack.service.ICustomerService;
import com.fullstack.vo.ResponseVO;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Comparator;
import java.util.List;

@RestController
@RequestMapping("/customers")
@RequiredArgsConstructor
@Slf4j
public class CustomerController {

    private final ICustomerService customerService;

    @PostMapping("/save")
    public ResponseEntity<Customer> save(@Valid @RequestBody Customer customer) {

        log.info("@@@@@@Trying to save data for customer:" + customer.getCustomerName());
        return new ResponseEntity<>(customerService.save(customer), HttpStatus.CREATED);
    }

    @GetMapping("/signin/{customerEmailId}/{customerPassword}")
    public ResponseEntity<Boolean> signIn(@PathVariable String customerEmailId, @PathVariable String customerPassword) {

        return new ResponseEntity<>(customerService.signIn(customerEmailId, customerPassword), HttpStatus.OK);
    }

    //Sort byname
    @GetMapping("/sortbyname")
    public ResponseEntity<List<Customer>> sortByName(){
        return new ResponseEntity<>(customerService.findAll().stream().sorted(Comparator.comparing(Customer::getCustomerName).reversed()).toList(),HttpStatus.OK);
    }


    //Filter By Address
    @GetMapping("/searchbyaddress/{customerAddress}")
    public ResponseEntity<List<Customer>> searchByAddress(@PathVariable String customerAddress){
        return new ResponseEntity<>(customerService.findAll().stream().filter(customer -> customer.getCustomerAddress().equalsIgnoreCase(customerAddress)).toList(),HttpStatus.OK);
    }


    @GetMapping("/findbyid/{customerId}")
    public ResponseEntity<ResponseVO> findById(@PathVariable long customerId){
        return new ResponseEntity<>(customerService.findById(customerId),HttpStatus.OK);
    }

    @GetMapping("/findall")
    public ResponseEntity<List<Customer>> fidnAll(){
        return new ResponseEntity<>(customerService.findAll(),HttpStatus.OK);
    }

    @GetMapping("/findbyname/{customerName}")
    public ResponseEntity<List<Customer>> findByName(@PathVariable String customerName){
        return new ResponseEntity<>(customerService.findByName(customerName),HttpStatus.OK);
    }

    @PutMapping("/update/{customerId}")
    public ResponseEntity<Customer> update(@PathVariable long customerId,@Valid @RequestBody Customer customer){
        return new ResponseEntity<>(customerService.update(customerId,customer),HttpStatus.CREATED);
    }

    @PatchMapping("/changeaddress/{customerId}/{customerAddress}")
    public ResponseEntity<Customer> changeAddress(@PathVariable long customerId,@PathVariable String customerAddress){
        return new ResponseEntity<>(customerService.changeAddress(customerId,customerAddress),HttpStatus.CREATED);
    }

    @DeleteMapping("/deletebyid/{customerId}")
    public ResponseEntity<String> deleteById(@PathVariable long customerId){
        customerService.deleteById(customerId);
        return new ResponseEntity<>("Record deleted Successfully",HttpStatus.OK);
    }

}
