package com.shiva.SpringBoot.great_kart.Entity;


import jakarta.persistence.*;

@Entity
//@Table(name = "tablename")  if we want to custom table name

public class Product {

    @Id
    @GeneratedValue
    private  Long id;

//    @Column(name = "col name") custom column name

    private  String name;
    private  Long price;

    public Product(){}

    public Product(Long id, String name, Long price) {
        this.id = id;
        this.name = name;
        this.price = price;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public Long getPrice() {
        return price;
    }
}
