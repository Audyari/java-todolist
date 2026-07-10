package com.example;
    
/**
 * 
 *
 */
public class Dog implements GuardDog {
    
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
    public void train() {
        System.out.println(name + " train Bermain lagi");
    }

    @Override
    public void guard() {
        System.out.println(name + " guard Bermain lagi");
    }

    public void display(){
        System.out.println(name + " Display");
    }

}
