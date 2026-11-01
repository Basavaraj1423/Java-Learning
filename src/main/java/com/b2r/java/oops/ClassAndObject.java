package com.b2r.java.oops;

/*
Object:
- An object is an instance of a class.
- An object has state (data) and behavior (methods).
- Objects are generally created using the `new` keyword.

Example:
Employee emp = new Employee();

Here:
Employee → class/type
emp → reference variable
new Employee() → object creation

Class:
- A class is a blueprint/template for creating objects.
- A class defines the properties (state) and behaviors (methods) of its objects.
- A class can be used to create multiple objects.

Example:
class Employee {
    int id;
    String name;

    void work() {
        System.out.println("Working");
    }
}

Here:
id, name → state/properties
work() → behavior

Important:
- One class → multiple objects are possible.
- Each object has its own instance variables/state.
- Two references can point to the same object.

Example:
Employee e1 = new Employee();
Employee e2 = e1;

Here, e1 and e2 refer to the same object.

`this` keyword:
- `this` refers to the current object.
- It is commonly used when instance variables and parameters have the same name.

Example:
Employee(int id, String name) {
    this.id = id;
    this.name = name;
}

Class vs Object:
Class → Blueprint
Object → Instance
Class → Defines structure
Object → Contains actual values/state
 */
class Employee {
	int id;
	String name;
	String role;
	int experience;

	public Employee(int id, String name, String role, int experience) {
		this.id = id;
		this.name = name;
		this.role = role;
		this.experience = experience;
	}
}

public class ClassAndObject {

	public static void main(String args[]) {
		Employee b = new Employee(301, "Steve", "Java Developer", 9);
		System.out.println("Employee Id : " + b.id + "\nEmployee Name : " + b.name + "\nEmployee Role : " + b.role
				+ "\nEmployee Expeience :" + b.experience);
	}

}
