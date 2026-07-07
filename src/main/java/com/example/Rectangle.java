package com.example;

class Rectangle extends Shape {
    int getCorner() {
        return 10;
    }

    int getParentCorner() {
        return super.getCorner();
    }
}
