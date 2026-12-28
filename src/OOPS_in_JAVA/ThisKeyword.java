package OOPS_in_JAVA;

import java.util.SortedMap;

public class ThisKeyword {

    static class Student {
        String name;
        int age;


        Student(String name, int age) {
            this.age = age;
            this.name = name;

            System.out.println("the student name is = " + name);
            System.out.println("the age of Student is = " + age);
        }
    }

    public static void main(String[] args) {
        Student s=new Student("sanjana",20);
    }
}
