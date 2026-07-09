package com.example;
    
/**
 * 
 *
 */
public class Bird extends Animal {
   
    public Bird(String name, int age) {
        super(name, age);
    }
   
    @Override    
    public String sound() {
        return name + " Burung Berkicau";
    }

}
