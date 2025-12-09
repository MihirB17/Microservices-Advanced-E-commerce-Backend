package com.fullstack.service;

import com.fullstack.entity.Product;
import com.fullstack.repository.ProductRespository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class ProductService implements IProductService {

    private final ProductRespository productRespository;

    @Override
    public Product save(Product product) {
        return productRespository.save(product);
    }

    @Override
    public Optional<Product> findById(Long productId) {
        return productRespository.findById(productId);
    }

    @Override
    public List<Product> findAll() {
        return productRespository.findAll();
    }

    @Override
    public List<Product> findByName(String prodcutName) {
        return productRespository.findByProductName(prodcutName);
    }
}
