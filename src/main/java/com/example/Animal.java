package com.example;
    
/**
 * 
 *
 */
public class Animal {
   
    String name;

    Animal(String name) {
        this.name = name;
    }

    String sound() {
        return "Animal Sound";
    }

    String display() {
        return "Animal " + name;
    }

}
