package com.example;
    
/**
 * 
 *
 */
public class Dog implements Animal, Pet {
    
    private String name;
         
    public Dog(String name) {
        this.name = name;
    }
   
    @Override    
    public void sound() {
        System.out.println(name + " Dog Sound");
    }

    @Override
    public void eat() {
        System.out.println(name + " Makan");
    }
    
    @Override
    public void play() {
        System.out.println(name + " play Bermain bola");
    }

    @Override
    public void sleep() {
        System.out.println(name + " Tidur dari Dog");
    }

    public void display(){
        System.out.println(name + " Display");
    }

}
