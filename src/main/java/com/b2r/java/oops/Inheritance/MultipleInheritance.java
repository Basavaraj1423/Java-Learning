package com.b2r.java.oops.Inheritance;

interface Building {
    public void rent();
}

interface Room{
    public void buy();
}
/*
// This line will cause a compilation error if both both Building and Room were classes instead of interfaces, 
// because Java does not support multiple inheritance with classes. However, since they are interfaces, 
// this is valid.
*/
class Villa implements Building, Room { 
    public void sell() {
        System.out.println("Selling a villa...");
    }
    public void rent() {
        System.out.println("Renting a villa...");
    }
    public void buy() {
        System.out.println("Buying a villa...");
    }
}
public class MultipleInheritance {
    public static void main(String[] args) {
        Villa villa = new Villa();
        villa.sell();
        villa.rent();
        villa.buy();
    }
}
