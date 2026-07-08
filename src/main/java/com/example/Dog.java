package com.example;
    
/**
 * 
 *
 */
public class Dog extends Animal {
   
    Dog(String name) {
        super(name);
    }
   
    @Override    
    String sound() {
        return "Dog Animal Sound";
    }

    void scratch() {
       System.out.println("Animal Menggogg " + name);
    }

}
