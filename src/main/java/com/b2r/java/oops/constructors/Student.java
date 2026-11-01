/**
 * 
 */
package com.b2r.java.oops.constructors;

/**
 * 
 */
public class Student {

	int id;
	String name;
	int marks;
	/**
	 * 
	 */
	public Student() {
		id = 101;
		name = "Walter White";
		marks = 90;
	}
	public void display() {
		System.out.println("ID : " + id + "\nName : " + name + "\nMarks : " + marks);
	}

	/**
	 * @param args
	 */
	public static void main(String[] args) {
		Student s = new Student();
		s.display();

	}

}
