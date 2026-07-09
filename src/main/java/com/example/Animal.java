package com.example;
    
/**
 * 
 *
 */
public abstract class Animal {
   
    protected String name;
    protected int age;


    public Animal(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public abstract String sound();
        
    public void display() {
        System.out.println("Name: " + name + " Umur: " + age + " Tahun");
    }

    public void eat() {
        System.out.println(name + " Sedang Makan");
    }

}
