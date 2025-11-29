package com.elbaheleng.ProductInventoryManager.repo;

import com.elbaheleng.ProductInventoryManager.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProductRepo extends JpaRepository<Product,Integer> {

    @Query("SELECT p from Product p WHERE " +
                       "LOWER(p.name) LIKE LOWER(CONCAT('%',:search,'%'))")
    List<Product> searchProducts(String search);
}
