package com.webapp.ecommerce.service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.springframework.stereotype.Service;

import com.webapp.ecommerce.model.Product;
@Service
public class ProductService {
   List<Product> products =new ArrayList<>(Arrays.asList( new Product(101,"cooler",5000),new Product(102," AC", 25000)));
    public List<Product> getproducts(){
        return products;
    }

    public Product getproductByid(int productid) {
        for(Product product : products) {
            if(product.getProductid() == productid) {
                return product;
            }
        }
        return null;
    }

    public void addproduct(Product prod) {
       products.add(prod);
       System.out.println("product added sucessfully");
    }

    public Product updateproduct(Product updated) {
        for(Product product : products) {
            if(product.getProductid() == updated.getProductid()) {
                if(updated.getProductname() != null) {
                    product.setProductname(updated.getProductname());
                }
                product.setPrice(updated.getPrice());
                return product;
            }
        }
        return null;
    }

    public void delproductbyid(int prodid) {
        for(Product product:products){
            if(product.getProductid()==prodid){
                products.remove(product);
                break;
            }
        }
    }
}
