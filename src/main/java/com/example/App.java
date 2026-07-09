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
        System.out.println(product.name);

        System.out.println(product.getPrice());
        
        AppSubclass appSubclass = new AppSubclass("Makanan", 1000);
        System.out.println(appSubclass.name);
        System.out.println(appSubclass.getPrice());
    }
}

class AppSubclass extends Product {

    public AppSubclass(String name, int price) {
        super(name, price);
        System.out.println("AppSubclass");
        System.out.println(super.category);
    }        

}
