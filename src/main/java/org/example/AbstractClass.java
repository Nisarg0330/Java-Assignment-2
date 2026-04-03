package org.example;

abstract class AbstractClass {
    abstract void draw();
}

class Circle extends AbstractClass {
    void draw(){
        System.out.println("Drawing Circle");
    }
}
