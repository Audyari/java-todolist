package com.example;
    
/**
 * 
 *
 */
public class Cat implements Animal, Pet {
   
    private String name;
         
    public Cat(String name) {
        this.name = name;
    }
   
    @Override    
    public void sound() {
        System.out.println(name + " Cat Sound");
    }

    @Override
    public void play() {
        System.out.println(name + " Bermain tali");
    }

    public void suara(){
        System.out.println(name + "Meongg meong");
    }
}
