package com.b2r.java.oops.constructors;

public class CopyConstructor {
    
    private String name;
    private int age;

    // Parameterized constructor
    public CopyConstructor(String name, int age) {
        this.name = name;
        this.age = age;
    }

    // Copy constructor
    public CopyConstructor(CopyConstructor other) {
        this.name = other.name;
        this.age = other.age;
    }

    public void display() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
    }

    public static void main(String[] args) {
        CopyConstructor original = new CopyConstructor("Tony", 45);
        CopyConstructor copy = new CopyConstructor(original);

        System.out.println("Original Object:");
        original.display();

        System.out.println("\nCopied Object:");
        copy.display();
    }
}
