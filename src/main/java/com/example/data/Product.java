package com.example.data;
    
/**
 * 
 *
 */
public class Product {
   
    public String name;
    private int price;
    protected String category = "Elektronik";
    String description;

    public Product(String name, int price) {
        this.name = name;
        this.price = price;
    }

    public int getPrice() {
        return this.price;
    }

}
