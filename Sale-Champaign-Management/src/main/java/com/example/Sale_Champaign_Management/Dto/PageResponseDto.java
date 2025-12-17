package com.example.Sale_Champaign_Management.Dto;

import com.example.Sale_Champaign_Management.Model.Product;

import java.util.List;

public class PageResponseDto {
    private List<Product> products;
    private int page;
    private int pagesize;
    private int totalpage;

    public List<Product> getProducts() {
        return products;
    }

    public void setProducts(List<Product> products) {
        this.products = products;
    }

    public int getPage() {
        return page;
    }

    public void setPage(int page) {
        this.page = page;
    }

    public int getPagesize() {
        return pagesize;
    }

    public void setPagesize(int pagesize) {
        this.pagesize = pagesize;
    }

    public int getTotalpage() {
        return totalpage;
    }

    public void setTotalpage(int totalpage) {
        this.totalpage = totalpage;
    }
}