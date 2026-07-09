package com.example;

import com.example.data.Product;
import java.util.ArrayList;

/**
 * 
 *
 */
public class App {
    public static void main(String[] args) {

        ArrayList<String> list = new ArrayList<>();
        list.add("audy1");
        list.add("audy2");
        list.add("audy3");
        System.out.println(list);
    }
}

class AppSubclass extends Product {

    public AppSubclass(String name, int price) {
        super(name, price);
        System.out.println("AppSubclass");
        System.out.println(super.category);
    }        

}
