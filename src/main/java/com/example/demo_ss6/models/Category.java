package com.example.demo_ss6.models;

import jakarta.persistence.*;
import java.util.HashSet;
import java.util.Set;

@Entity
public class Category {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(nullable = true, unique = true)
    private String title;

    @ManyToMany(mappedBy = "categories")
    private Set<Product> products = new HashSet<Product>();

    public Category() {
    }

    public Category(int id, String title, Set<Product> products) {
        this.id = id;
        this.title = title;
        this.products = products;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public Set<Product> getProducts() {
        return products;
    }

    public void setProducts(Set<Product> products) {
        this.products = products;
    }
}

