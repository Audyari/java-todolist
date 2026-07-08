package com.example;

/**
 * 
 *
 */
public class App {
    public static void main(String[] args) {

        Animal animal = new Animal("Animal");

        Dog dog = new Dog("Dog");
        Animal cat = new Cat("Cat");

        System.out.println(animal.display());
        System.out.println(animal.sound());

        System.out.println(dog.display());
        System.out.println(dog.sound());

        System.out.println(cat.display());
        System.out.println(cat.sound());

        System.out.println("=== Type Check & Casts ===");

        sayHello(new Animal("Animal"));
        sayHello(new Dog("Dog"));
        sayHello(new Cat("Cat"));

    }

    static void sayHello(Animal animal) {
        if (animal instanceof Dog) {
            Dog dog = (Dog) animal;
            System.out.println("Hello " + dog.name);
            dog.scratch();
        } else if (animal instanceof Cat) {
            Cat cat = (Cat) animal;
            System.out.println("Hello " + cat.name);
            cat.scratch();
        } else {
            System.out.println("Hello Animal " + animal.name);
        }
    }
}
