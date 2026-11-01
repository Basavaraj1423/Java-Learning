package com.b2r.java.oops.constructors;

public class ConstructorUsingThisMethod {

    public ConstructorUsingThisMethod() {
        this(10);
        System.out.println("Default constructor");
    }

    public ConstructorUsingThisMethod(int a) {
        this(10, 20);
        System.out.println("Constructor with one parameter: " + a);
    }

    public ConstructorUsingThisMethod(int a, int b) {
        System.out.println("Constructor with two parameters: " + a + ", " + b);
    }

    public static void main(String[] args) {
        ConstructorUsingThisMethod obj = new ConstructorUsingThisMethod();
    }
}
