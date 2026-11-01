package com.b2r.java.oops.constructors;

public class Employee {

	int id;
	String name;
	double salary;
	
	public Employee(int i, String n, double s) {
		this.id = i;
		this.name = n;
		this.salary = s;
	}
	
	void display() {
		System.out.println("ID : " + id + "\nName : " + name + "\nSalary : " + salary);
	}

	public static void main(String[] args) {
		Employee employee = new Employee(101, "Jessy Pinkman", 150000.00);
		employee.display();

	}

}
