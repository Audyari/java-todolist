package com.example;

class VicePresident extends Manager {

    String division;

    VicePresident() {
        super();
        this.division = "Umum";
        System.out.println("4. VicePresident constructor dipanggil");
    }

    VicePresident(String name) {
        super(name);
        this.division = "Umum";
        System.out.println("5. VicePresident constructor dipanggil");
    }

    VicePresident(String name, String company, String division) {
        super(name, company);
        this.division = division;
        System.out.println("6. VicePresident constructor dipanggil");
    }

}
