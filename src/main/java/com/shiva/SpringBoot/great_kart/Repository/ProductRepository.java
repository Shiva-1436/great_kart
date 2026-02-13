package com.shiva.SpringBoot.great_kart.Repository;

import com.shiva.SpringBoot.great_kart.Entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.Optional;

public interface ProductRepository extends JpaRepository<Product,Long> {

    Optional<Product> findByName(String Name);
//
//    @Query("select * from products where name=?1")
//    Product someCustomQuery(String name ,String price);  //to write custom queries


}


