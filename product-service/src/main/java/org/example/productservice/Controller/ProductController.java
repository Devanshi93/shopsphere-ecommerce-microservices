package org.example.productservice.Controller;

import lombok.RequiredArgsConstructor;
import org.example.productservice.Entity.Product;
import org.example.productservice.Services.ProductService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/products")
@RequiredArgsConstructor
public class ProductController {

    private final ProductService productService;

    @PostMapping
    public Product create(@RequestBody Product product){
        return productService.create(product);
    }
    @GetMapping
    public List<Product> getAll(){
        return  productService.getAll();
    }
}
