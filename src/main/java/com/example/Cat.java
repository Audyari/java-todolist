package com.example;
    
/**
 * 
 *
 */
public class Cat extends Animal {
   
    Cat(String name) {
        super(name);
    }

    @Override    
    String sound() {
        return "Cat Animal Sound";
    }

    void scratch() {
        System.out.println("Animal Mencakar" + name);
    }

}
