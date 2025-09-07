package com.youtube.project.ecommerce_backend.api.controller.product;

import com.youtube.project.ecommerce_backend.model.Product;
import com.youtube.project.ecommerce_backend.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/product")
public class ProductController {
    @Autowired
    private  ProductService productService;


    @GetMapping
    public List<Product> getProducts() {
        return productService.getProducts();
    }
}
