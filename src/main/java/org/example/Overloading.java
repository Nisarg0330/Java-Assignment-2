package org.example;

public class Overloading {
    Overloading() {
        System.out.println("Default Constructor");
    }

    Overloading(int a) {
        System.out.println("Parameterized: " + a);
    }

    public static void main(String[] args) {
        new Overloading();
        new Overloading(10);
    }
}
