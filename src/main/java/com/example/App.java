package com.example;

import com.example.util.Calculator;
import com.example.data.Product;

/**
 * 
 *
 */
public class App {
    public static void main(String[] args) {

        int result = Calculator.add(10, 20);
        System.out.println(result);

        Product product = new Product("Makanan", 1000);
        product.getProduct();
    }
}
