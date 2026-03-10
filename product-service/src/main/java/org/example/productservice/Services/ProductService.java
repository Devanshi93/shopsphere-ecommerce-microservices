package org.example.productservice.Services;

import lombok.RequiredArgsConstructor;
import org.example.productservice.Entity.Product;
import org.example.productservice.Repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductService {

    private final ProductRepository productRepository;

    public Product create(Product product){
        return productRepository.save(product);
    }

    public List<Product> getAll(){
        return productRepository.findAll();
    }
}
