package com.elbaheleng.ProductInventoryManager.controller;

import com.elbaheleng.ProductInventoryManager.model.Product;
import com.elbaheleng.ProductInventoryManager.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin(origins = "http://localhost:5174")
public class ProductController {

    @Autowired
    ProductService service;

    @GetMapping("/get-all-products")
    public List<Product> getAllProducts(@RequestParam(required = false) String search) {
        if (search != null && !search.isEmpty()) {
            return service.searchProducts(search);
        }
        return service.getAllProducts();
    }

    @PostMapping("/add-product")
    public Product addProduct(@RequestBody Product product){
        return service.addProduct(product);
    }

    @GetMapping("/get-a-product/{proID}")
    public Product getAProduct(@PathVariable int proID){
        return service.getAProduct(proID);
    }


    @PutMapping("/edit-a-product/{proID}")
    public Product editAProduct(@PathVariable int proID, @RequestBody Product product){
        return service.editAProduct(proID,product);
    }

    @DeleteMapping("/delete-product/{proID}")
    public void deleteAProduct(@PathVariable int proID){
        service.deleteAProduct(proID);
    }

}
