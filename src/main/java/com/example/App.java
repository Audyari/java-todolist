package com.example;

import com.example.data.Product;

/**
 * 
 *
 */
public class App {
    public static void main(String[] args) {
    
        Dog dog = new Dog("Anjing Helli");
       
        dog.sound();
        dog.sleep();
        dog.eat();
        dog.play();
   }
}

class AppSubclass extends Product {

    public AppSubclass(String name, int price) {
        super(name, price);
        System.out.println("AppSubclass");
        System.out.println(super.category);
    }

}
