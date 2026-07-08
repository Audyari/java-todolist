package com.example.data;
    
/**
 * 
 *
 */
public class Product {
   
    String name;
    int price;

    public Product(String name, int price) {
        this.name = name;
        this.price = price;
    }

    public void getProduct() {
        System.out.println("nama = " + name + " price = " + price);
    }

}
