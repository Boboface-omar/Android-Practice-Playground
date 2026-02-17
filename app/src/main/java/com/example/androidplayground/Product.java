package com.example.androidplayground;

public class Product {
    // Attributs
    private String name;
    private String description;
    private  double price;
    private int imgSrc;

    // Constructeur
    public Product(String name, String description, double price, int imgSrc) {
        this.name = name;
        this.description = description;
        this.price = price;
        this.imgSrc = imgSrc;
    }

    // GETTERS
    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    public double getPrice() {
        return price;
    }

    public int getImgSrc() {
        return imgSrc;
    }

}
