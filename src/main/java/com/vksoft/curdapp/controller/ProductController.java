package com.vksoft.curdapp.controller;

import com.vksoft.curdapp.model.Product;
import com.vksoft.curdapp.service.ProductService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/product")
public class ProductController {

    private ProductService productService;

    public ProductController(ProductService productService){
        this.productService = productService;
    }

    @GetMapping
    public ResponseEntity<?> getProducts(){

        List<Product> list = productService.getAllProducts();

        return ResponseEntity.ok().body(list);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getProductById(@PathVariable("id") int id){
        Product product = productService.getProductById(id);
        return ResponseEntity.ok().body(product);
    }

    @PostMapping
    public ResponseEntity<?> createProduct(@RequestBody Product product){
        String createdProduct = productService.addProduct(product);
        return ResponseEntity.status(201).body(createdProduct);
    }

    @PutMapping
    public ResponseEntity<?> updateProduct(@RequestBody Product product){
        Product updatedProduct = productService.updateProduct(product);
        return ResponseEntity.ok().body(updatedProduct);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteProduct(@PathVariable("id") int id){
        String resp = productService.deleteProduct(id);
        return ResponseEntity.ok().body(resp);
    }
}
