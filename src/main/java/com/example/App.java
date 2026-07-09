package com.example;

import com.example.data.Product;

/**
 * 
 *
 */
public class App {
    public static void main(String[] args) {

        Dog dog = new Dog("Dog Kecil", 3);
        Cat cat = new Cat("Cat Kecil", 2);
        Bird bird = new Bird("Bird Kecil", 1);

        System.out.println(dog.sound());
        System.out.println(cat.sound());
        System.out.println(bird.sound());

    }
}

class AppSubclass extends Product {

    public AppSubclass(String name, int price) {
        super(name, price);
        System.out.println("AppSubclass");
        System.out.println(super.category);
    }        

}
