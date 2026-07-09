package com.example;
    
/**
 * 
 *
 */
public class Cat extends Animal {
   
    public Cat(String name, int age) {
        super(name, age);
    }

    @Override    
    public String sound() {
        return name + " Cat Animal Sound";
    }

}
