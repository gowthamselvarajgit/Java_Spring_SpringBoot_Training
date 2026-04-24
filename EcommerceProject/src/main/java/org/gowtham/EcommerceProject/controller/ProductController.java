package org.gowtham.EcommerceProject.controller;

import org.gowtham.EcommerceProject.model.Product;
import org.gowtham.EcommerceProject.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
//@RestController
public class ProductController {
    @Autowired
    ProductService productService;

    @GetMapping("/")
    public String showLandingPage(){
        return "landing";
    }

    @GetMapping("/products")
    public String showAllProducts(Model model){
        List<Product> products = productService.getAllProducts();
        model.addAttribute("products", products);
        return "index";
    }

    @GetMapping("/add-product")
    public String addProduct(Model model){
        model.addAttribute("product", new Product());
        return "addproduct";
    }

}
