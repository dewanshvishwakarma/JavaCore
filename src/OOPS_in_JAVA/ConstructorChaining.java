package OOPS_in_JAVA;

import java.sql.Struct;

public class ConstructorChaining {

    static class Student{
        String name;
        int age;
        int roll;

        Student(){
            this("arjun");
            System.out.println("this is default constructor");
        }

        Student(String name){
            this(name,20);
            System.out.println("this is an one parameter constructor");
        }

        Student(String name,int age){
            this.name = name;
            this.age = age;
            System.out.println("this is an two parameter constructor");
        }
    }

    public static void main(String[] args) {
        Student s1=new Student();
    }
}
