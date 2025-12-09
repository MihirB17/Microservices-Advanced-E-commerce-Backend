package com.fullstack.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/")
public class FallBackController {

    @GetMapping("/customer-fallck")
    public ResponseEntity<String> customerFallBack(){
        return new ResponseEntity<>("Customer Service is down", HttpStatus.OK);
    }

    @GetMapping("/product-fallck")
    public ResponseEntity<String> productFallBack(){
        return new ResponseEntity<>("Product Service is down", HttpStatus.OK);
    }

    @GetMapping("/order-fallck")
    public ResponseEntity<String> orderFallBack(){
        return new ResponseEntity<>("Order Service is down", HttpStatus.OK);
    }

    @GetMapping("/ping")
    public ResponseEntity<String> ping(){
        return new ResponseEntity<>("ping", HttpStatus.OK);
    }

}
