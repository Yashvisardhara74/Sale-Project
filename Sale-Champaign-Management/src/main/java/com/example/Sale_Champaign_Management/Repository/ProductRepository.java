package com.example.Sale_Champaign_Management.Repository;

import com.example.Sale_Champaign_Management.Model.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product,Integer> {

}