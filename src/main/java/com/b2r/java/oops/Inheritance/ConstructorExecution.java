package com.b2r.java.oops.Inheritance;

class Politics {
    public Politics() {
        System.out.println("Politics is created");
    }
}
class Government extends Politics {
    public Government() {
        System.out.println("Government is created");
    }
}
class State extends Government {
    public State() {
        System.out.println("State is created");
    }
}
public class ConstructorExecution {
    public static void main(String[] args) {
        State state = new State();
    }
}
