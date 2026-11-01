package com.b2r.java.oops;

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
