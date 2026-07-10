package com.example;
    
/**
 * 
 *
 */
public interface Animal {

    void sound();

    default void sleep() {
        System.out.println("Tidur ... dari interface");
    }

    default void eat() {
        System.out.println("Makan dari interface");
    }
}
