package com.b2r.java.oops.Inheritance;

class Pen {
    void write() {
        System.out.println("writing...");
    }
}

class BluePen extends Pen {
    void color() {
        System.out.println("Blue color");
    }
}

class RedPen extends Pen {
    void color() {
        System.out.println("Red color");
    }
}

public class HierarchicalInheritance {
    public static void main(String[] args) {
        // The variable type and the object's type are both BluePen. BluePen inherits
        // write() from Pen and declares color(), so both methods can be called.
        BluePen bluePen = new BluePen();
        bluePen.write();
        bluePen.color();
        
        // RedPen also inherits write() from Pen and declares its own color().
        RedPen redPen = new RedPen();
        redPen.write();
        redPen.color();

        // The reference is declared as Pen, but it refers to a BluePen object.
        // Calls are checked against the declared type: Pen has write(), but not
        // color(). The cast exposes BluePen's color() to the compiler. This cast
        // succeeds at runtime because the referenced object really is a BluePen.
        Pen pen = new BluePen();
        pen.write();
        ((BluePen) pen).color(); // Type casting to access the color() method of BluePen

        // Same principle: pen2 is a Pen reference to a RedPen object. The cast is
        // safe because the actual object is RedPen; casting does not change the object.
        Pen pen2 = new RedPen();
        pen2.write();
        ((RedPen) pen2).color(); // Type casting to access the color() method of RedPen
    }
}
