package com.example;
    
/**
 * 
 *
 */
public interface Pet {

    default void play() {
        System.out.println("Bermain ...dari interface Pet");
    }

    default void sleep() {
        System.out.println("Tidur ...dari interface Pet");
    }

}
