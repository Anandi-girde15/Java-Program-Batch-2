package com.anandi;

class Person {
    String name;

    Person(String name) {
        this.name = name;
        System.out.println("Name: " + name);
    }
}

public class student1 extends Person {
    String course;

    student1(String name, String course) {
        super(name); 
        this.course = course;
        System.out.println("Course: " + course);
    }

    public static void main(String[] args) {
        student1 obj = new student1("Sohail", "Java");
    }

}
