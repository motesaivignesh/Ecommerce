package com.webapp.ecommerce.service;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.webapp.ecommerce.Repository.Productrepo;
import com.webapp.ecommerce.model.Product;
@Service
public class ProductService {
@Autowired
Productrepo repo;
    public List<Product> getproducts(){
        return repo.findAll();
    }


    public Optional<Product> getproductByid(int productid) {
        return repo.findById(productid);
    }

    public void addproduct(Product prod) {
    repo.save(prod);
    }

    public void updateproduct(Product updated) {
        repo.save(updated);
    }

    public void delproductbyid(int prodid) {
        repo.deleteById(prodid);
    }
}
    