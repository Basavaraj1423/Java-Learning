package com.b2r.java.oops.constructors;

public class ConstructorexceptionValidation {
    int age;

    public ConstructorexceptionValidation(int age) {
        if (age < 18) {
            throw new IllegalArgumentException("Age cannot be less than 18");
        } else if (age > 50) {
            throw new IllegalArgumentException("Age cannot be greater than 50");
        } else {
            this.age = age;
        }
    }

    public static void main(String[] args) {
        try {
            ConstructorexceptionValidation person1 = new ConstructorexceptionValidation(-5);
        } catch (IllegalArgumentException e) {
            System.out.println("Exception: " + e.getMessage());
        }

        try {
            ConstructorexceptionValidation person2 = new ConstructorexceptionValidation(60);
        } catch (IllegalArgumentException e) {
            System.out.println("Exception: " + e.getMessage());
        }

        try {
            ConstructorexceptionValidation person3 = new ConstructorexceptionValidation(30);
            System.out.println("Person age: " + person3.age);
        } catch (IllegalArgumentException e) {
            System.out.println("Exception: " + e.getMessage());
        }
    }
}
