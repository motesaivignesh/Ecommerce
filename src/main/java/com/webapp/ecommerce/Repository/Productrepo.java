package com.webapp.ecommerce.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.webapp.ecommerce.model.Product;

@Repository
public interface Productrepo extends JpaRepository<Product, Integer> {
    
}
