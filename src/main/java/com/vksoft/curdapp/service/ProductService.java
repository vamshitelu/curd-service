package com.vksoft.curdapp.service;

import com.vksoft.curdapp.exception.ProductNotFoundException;
import com.vksoft.curdapp.model.Product;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ProductService {

    List<Product> list = getProducts();

    public Product getProductById(int id){

        return list.stream()
                .filter(x -> x.getProductId() == id)
                .findFirst()
                .orElseThrow(() -> new ProductNotFoundException("Product Not available"));

    }

    public List<Product> getAllProducts(){
        return  list;
    }

    public String addProduct(Product product){
        int id = list.size();
        product.setProductId(id+1);
        list.add(product);
        return "Product added successfully";
    }

    public Product updateProduct(Product updateProduct){
        Product prod = list.stream().filter(x -> x.getProductId() == updateProduct.getProductId())
                .findFirst()
                .orElseThrow(() -> new ProductNotFoundException("Product Not available"));
        list.set(list.indexOf(prod), updateProduct);
        return updateProduct;
    }

    public String deleteProduct(int id){
        Product prod = list.stream().filter(x-> x.getProductId() == id)
                .findFirst()
                .orElseThrow(() -> new ProductNotFoundException("Product Not available"));
        list.remove(prod);
        return "Product deleted successfully!";
    }


    public List<Product> getProducts(){
        List<Product> products = new ArrayList<>();

        Product product = new Product(1, "IPhone 17", "mobile", 20L, 96000.00);
        products.add(product);

        Product product1 = new Product(2, "Samsung Fold 7", "mobile", 10L, 86000.00);
        products.add(product1);

        Product product2 = new Product(3, "Samsung Galaxy S23", "mobile", 15L, 76000.00);
        products.add(product2);

        Product product3 = new Product(4, "Google Pixel 8", "mobile", 20L, 96000.00);
        products.add(product3);

        Product product4 = new Product(5, "OnePlus 11", "mobile", 20L, 96000.00);
        products.add(product4);

        return products;
    }

}


