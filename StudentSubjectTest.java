/*
 * Problem 3: Student Subjects
Problem Description
Design a program to demonstrate polymorphism with method overriding for displaying subjects.
Create a base class Student with a field:
name (String)
Method: displaySubjects() – prints "No subjects assigned"

Create subclasses ScienceStudent and ArtsStudent that extend Student and override displaySubjects() as follows:
ScienceStudent ->prints "Physics, Chemistry, Biology"
ArtsStudent ->prints "History, Literature, Geography"
Demonstrate the behavior by creating objects of each subclass and calling displaySubjects().

Input
Create ScienceStudent and ArtsStudent objects
Call displaySubjects() on each

Expected Output
Science Student Subjects: Physics, Chemistry, Biology
Arts Student Subjects: History, Literature, Geography

Another Test Case
Input:
Student s1 = new ScienceStudent()
Student s2 = new ArtsStudent()
s1.displaySubjects()
s2.displaySubjects()

Output:
Physics, Chemistry, Biology
History, Literature, Geography
 */

package com.inheritance;

import java.util.Scanner;

class Student{
	private String name;
	public Student(String name) {
		setName(name);
	}
	public String displaySubject() {
		return "No subject assigned";
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		if(!name.isEmpty()) {
			this.name = name;
		}
		else {
			System.out.println("Invalid Name.");
			System.exit(0);
		}
	}	
}
class ScienceStudent extends Student{
	
	public ScienceStudent(String name) {
		super(name);
	}
	@Override
	public String displaySubject() {
		return "Student Name: "+getName()
				+ "\nScience student subjects: Physics, Chemistry, Biology";
	}
}

class ArtsStudent extends Student{
	
	public ArtsStudent(String name) {
		super(name);
	}
	@Override
	public String displaySubject() {
		return "Student Name: "+getName()
				+ "\nArts student subjects: History, Literature, Geography";
	}
}

public class StudentSubjectTest {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter name:");
//		Student s1=new ScienceStudent(sc.nextLine());
//		System.out.println(s1.displaySubject());
		Student s2=new ArtsStudent(sc.nextLine());
		System.out.println(s2.displaySubject());
		sc.close();
		
	}

}
