package com.example;
    
/**
 * 
 *
 */
public class Child extends Parent {
   
    String name;

    Child(String childName) {
        super(childName);
        this.name = childName;
    }
    
    @Override
    void doIt(){
        System.out.println("Child Do It" + this.name);
        System.out.println("Parent name via super " + super.name);
    }
}
