package com.shiva.SpringBoot.great_kart.Controller;

import com.shiva.SpringBoot.great_kart.Entity.Product;
import com.shiva.SpringBoot.great_kart.Repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import  java.util.*;
import  java.lang.*;

@RestController
public class ProductController {
    @Autowired
    private ProductRepository productRepository;

    @GetMapping("/products")
    public List<Product> getAllProducts(){
//        return  List.of(new Product(1L,"tv",500L));

        return productRepository.findAll();
    }

    @PostMapping("/products")
    public Product addproduct(@RequestBody Product product){
        return productRepository.save(product);
    }


    @GetMapping("/products/{id}")
    public ResponseEntity<?> searchproduct(@PathVariable Long id){

        Optional<Product> product=productRepository.findById(id);

        if(product.isPresent()){
            return ResponseEntity.ok(product.get());
        }
        return  ResponseEntity.notFound().build();
    }

    @PatchMapping("/products")
    public Product update(@RequestBody Product product){
        return productRepository.save(product);
    }

    @DeleteMapping("/products/{id}")
    public void delete(@PathVariable Long id){
        productRepository.deleteById(id);
    }

    @GetMapping("/search-byName")
    public ResponseEntity<?> searchByName(@RequestParam String name){
        return productRepository.findByName(name).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

}
