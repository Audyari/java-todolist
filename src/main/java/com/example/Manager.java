package com.example;

class Manager {

    String name;
    String company;

    public Manager() {
        this.name = "Unknown";
        this.company = "Unknown";
        System.out.println("1. Manager constructor dipanggil");
    }

    public Manager(String name) {
        this(name, "PT. Grahakarya");
        System.out.println("2. Manager constructor dipanggil");
    }

    public Manager(String name, String company) {
        this.name = name;
        this.company = company;
        System.out.println("3. Manager constructor dipanggil");
    }

    public String getName(String name) {
        return "Hello " + name;
    }
}
