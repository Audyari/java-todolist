package com.example;
    
/**
 * 
 *
 */
public class Parent {
   
    String name;

    Parent() {
        this.name = "Parent";
    }

    Parent(String name) {
        this.name = name;
    }

    void doIt(){
        System.out.println("Parent Do It");
    }

}
