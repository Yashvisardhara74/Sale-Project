package com.example.Sale_Champaign_Management.Controller;

import com.example.Sale_Champaign_Management.Dto.PageResponseDto;
import com.example.Sale_Champaign_Management.Model.Product;
import com.example.Sale_Champaign_Management.Service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/product")
public class ProductController {

    @Autowired
    private ProductService productService;

    @PostMapping("/add")
    public List<Product> addProduct(@RequestBody List<Product> product){
        return productService.addproduct(product);
    }

    @GetMapping
    public PageResponseDto getProduct(
        @RequestParam int page,
        @RequestParam int pagesize
    ){
        return productService.getPaginatedProducts(page , pagesize);
    }
}
