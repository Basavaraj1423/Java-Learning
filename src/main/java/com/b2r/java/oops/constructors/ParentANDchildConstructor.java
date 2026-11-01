package com.b2r.java.oops.constructors;

class ParentConstructor {
    
    public ParentConstructor() {
        System.out.println("Parent Constructor");
    }
}

class ChildConstructor extends ParentConstructor {
    
    public ChildConstructor() {
        super(); // Call the parent constructor
        System.out.println("Child Constructor");
    }
}

public class ParentANDchildConstructor {
    public static void main(String[] args) {
        ChildConstructor child = new ChildConstructor();
    }
}
