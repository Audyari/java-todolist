package com.example;
    
/**
 * 
 *
 */
public class Dog extends Animal {
   
    public Dog(String name, int age) {
        super(name, age);
    }
   
    @Override    
    public String sound() {
        return name + " Dog Sound Guk Guk";
    }

    public void wagTail(){
        System.out.println(name + " Dog Wag Tail");
    }

}
