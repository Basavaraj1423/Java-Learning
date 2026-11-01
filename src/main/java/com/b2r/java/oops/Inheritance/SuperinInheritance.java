package com.b2r.java.oops.Inheritance;

class Employee {
    int id;
    String name;
    double salary;
    String hobby = "Playing Cricket";

    public Employee(int i, String n, double s) {
        this.id = i;
        this.name = n;
        this.salary = s;
    }

    void display() {
        System.out.println("ID : " + id + "\nName : " + name + "\nSalary : " + salary);
    }
}
public class SuperinInheritance extends Employee {
    String department;

    public SuperinInheritance(int i, String n, double s, String d) {
        super(i, n, s); // Calling the constructor of the superclass (Employee)
        this.department = d;
    }

    void display() {
        super.display(); // Calling the display method of the superclass (Employee)
        System.out.println("Department : " + this.department);
        System.out.println("Hobby : " + super.hobby);
    }

    public static void main(String[] args) {
        SuperinInheritance s = new SuperinInheritance(101, "Jessy Pinkman", 150000.00, "Sales");
        s.display();
    }

}
