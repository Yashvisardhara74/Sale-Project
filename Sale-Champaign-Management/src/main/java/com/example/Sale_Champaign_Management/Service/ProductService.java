package com.example.Sale_Champaign_Management.Service;

import com.example.Sale_Champaign_Management.Dto.PageResponseDto;
import com.example.Sale_Champaign_Management.Model.Product;
import com.example.Sale_Champaign_Management.Repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {

    @Autowired
    private ProductRepository productRepository;

    public List<Product> addproduct(List<Product> product) {

        for (Product p : product) {
            int mrp = p.getMrp();
            int discount = p.getDiscount();
            int finalprice = mrp - (mrp * discount / 100);
            p.setCurrentprice(finalprice);
        }
        return productRepository.saveAll(product);

    }

    public PageResponseDto getPaginatedProducts(int page, int pageSize) {
        Page<Product> productPage = productRepository.findAll(PageRequest.of(page - 1, pageSize));
        PageResponseDto response = new PageResponseDto();
        response.setProducts(productPage.getContent());
        response.setPage(page);
        response.setPagesize(pageSize);
        response.setTotalpage(productPage.getTotalPages());
        return response;
    }
}