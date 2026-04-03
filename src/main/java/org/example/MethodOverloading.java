package org.example;

public class MethodOverloading {
    int sum(int a, int b) {
        return a + b;
    }

    double sum(double a, double b) {
        return a + b;
    }

    public static void main(String[] args) {
        MethodOverloading obj = new MethodOverloading();
        System.out.println(obj.sum(2,3));
        System.out.println(obj.sum(2.5,3.5));
    }
}
