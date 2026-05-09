package com.webapp.ecommerce.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
public class Homecontroller {
    @RequestMapping("/h") 
    public String greet(){
        return "Hellooooo";
    }
}