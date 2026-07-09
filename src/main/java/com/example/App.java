package com.example;

import com.example.data.Product;

/**
 * 
 *
 */
public class App {
    public static void main(String[] args) {

        Person person = new Person("Per", 20, "Jl. Kebon Jeruk");

        System.out.println(person.getName());
        System.out.println(person.getAge());
        System.out.println(person.getAddress());

        person.setAge(43);
        person.setAddress("Jl. Kebon Jeruk");
        person.setName("Audyari W");

        person.display();

        person.setAge(-1);
    }
}

class AppSubclass extends Product {

    public AppSubclass(String name, int price) {
        super(name, price);
        System.out.println("AppSubclass");
        System.out.println(super.category);
    }

}
