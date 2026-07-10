package com.example;
    
/**
 * 
 *
 */
public class Cat implements Animal {
   
    private String name;
         
    public Cat(String name) {
        this.name = name;
    }
   
    @Override    
    public void sound() {
        System.out.println(name + " Cat Sound");
    }

    public void suara(){
        System.out.println(name + "Meongg meong");
    }
}
