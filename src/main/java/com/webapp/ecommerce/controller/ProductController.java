package com.webapp.ecommerce.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.webapp.ecommerce.model.Product;
import com.webapp.ecommerce.service.ProductService;

@RestController
public class ProductController {
    @Autowired
    ProductService service;
    @RequestMapping("/products")
    public List<Product> getproducts(){
        return service.getproducts();
    }
    @RequestMapping("/products/{productid}")
    public Product getprodbyId(@PathVariable int productid){
        return service.getproductByid(productid);
    }
    @RequestMapping("/product")
    public void addproduct(@RequestBody Product prod){
        service.addproduct(prod);
    }
}
