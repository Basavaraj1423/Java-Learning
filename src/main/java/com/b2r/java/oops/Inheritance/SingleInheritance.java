package com.b2r.java.oops.Inheritance;

class Animal {
    public Animal() {
        System.out.println("Animal is created");
    }
    void eat() {
        System.out.println("eating...");
    }
}

class Dog extends Animal {
    public Dog() {
        System.out.println("Dog is created");
    }
    void bark() {
        System.out.println("barking...");
    }
}

public class SingleInheritance {
    public static void main(String[] args) {
        Animal dog = new Dog();
        dog.eat();
        ((Dog) dog).bark(); // Type casting to access the bark() method
    }
}
