package com.elbaheleng.ProductInventoryManager.service;

import com.elbaheleng.ProductInventoryManager.model.Product;
import com.elbaheleng.ProductInventoryManager.repo.ProductRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {

    @Autowired
    ProductRepo repo;

    public Product addProduct(Product product) {
       return repo.save(product);
    }

    public List<Product> getAllProducts(){
        return repo.findAll();
    }

    public Product getAProduct(int proID) {
        return repo.findById(proID).orElse(null);
    }

    public Product editAProduct(int proID, Product product) {
        Product pro = repo.findById(proID).orElse(null);
        if ( pro != null)
            return repo.save(product);
        return pro;
    }

    public void deleteAProduct(int proID) {
        repo.deleteById(proID);
    }

    public List<Product> searchProducts(String search) {
        return repo.searchProducts(search);
    }
}
