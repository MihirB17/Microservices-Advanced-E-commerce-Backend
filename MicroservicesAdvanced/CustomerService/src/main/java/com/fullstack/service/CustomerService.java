package com.fullstack.service;

import com.fullstack.entity.Customer;
import com.fullstack.exception.RecordNotFoundException;
import com.fullstack.repository.CustomerRepository;
import com.fullstack.vo.Order;
import com.fullstack.vo.Product;
import com.fullstack.vo.ResponseVO;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import com.fullstack.service.ICustomerService;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CustomerService implements ICustomerService {

    private final CustomerRepository customerRepository;

    private final OrderClient orderClient;

    private final ProductClient productClient;

    @Override
    public Customer save(Customer customer) {
        return customerRepository.save(customer);
    }


    @Override
    public ResponseVO findById(long customerId) {

        ResponseVO responseVO = new ResponseVO();

        Customer customer = customerRepository.findById(customerId).orElseThrow(()->new RecordNotFoundException("Customer ID Does not Exist"));

        responseVO.setCustomer(customer);

        Product product = productClient.findById(customer.getProductId());

        responseVO.setProduct(product);

        Order order = orderClient.findById(customer.getOrderId());

        responseVO.setOrder(order);

        return responseVO;
    }

    @Override
    public boolean signIn(String cutomerEmailId, String customerPassword) {


        //One Line Code for sign In
        return customerRepository.findByCustomerEmailIdAndCustomerPassword(cutomerEmailId,customerPassword)!=null;
    }

    @Override
    public List<Customer> findAll() {
        return customerRepository.findAll();
    }

    @Override
    public Customer update(Long customerId, Customer customer) {

        Customer customer1 = findById(customerId).getCustomer();

        customer1.setCustomerName(customer.getCustomerName());
        customer1.setCustomerAddress(customer.getCustomerAddress());
        customer1.setCustomerDOB(customer.getCustomerDOB());
        customer1.setCustomerEmailId(customer.getCustomerEmailId());
        customer1.setCustomerPassword(customer.getCustomerPassword());
        customer1.setCustomerDOB(customer.getCustomerDOB());


        return customerRepository.save(customer1);
    }

    @Override
    public Customer changeAddress(long customerId, String customerAddress) {

        Customer customer = findById(customerId).getCustomer();

        customer.setCustomerAddress(customerAddress);

        return save(customer);
    }

    @Override
    public void deleteById(long customerId) {
        customerRepository.deleteById(customerId);
    }

    @Override
    public List<Customer> findByName(String customerName) {
        return customerRepository.findByCustomerName(customerName);
    }
}
