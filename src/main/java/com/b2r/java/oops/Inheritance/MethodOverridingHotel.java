package com.b2r.java.oops.Inheritance;

abstract class Hotel {
    void welcome(){
        System.out.println("Welcome to Hotel");
    } ;
    void waiter(){
        System.out.println("Waiter is ready to serve");
    }
}

class EmpireHotel extends Hotel {
    @Override 
    public void welcome() {
        System.out.println("Welcome to Empire Hotel");
    }
    @Override 
    public void waiter() {
        System.out.println("Waiter is waiting for your order");
    }
}

class GrandHotel extends Hotel {
    @Override
    public void welcome() {
        System.out.println("Welcome to Grand Hotel");
    }
    @Override
    public void waiter() {
        System.out.println("Waiter is taking your order");
    }
}

public class MethodOverridingHotel {
    public static void main(String[] args) {
        Hotel empire = new EmpireHotel();
        Hotel grand = new GrandHotel();

        empire.welcome();
        empire.waiter();

        grand.welcome();
        grand.waiter();
    }
}
