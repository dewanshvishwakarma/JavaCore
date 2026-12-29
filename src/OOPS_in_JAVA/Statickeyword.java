package OOPS_in_JAVA;

class Student {

    String name;
    int age;

    static String college = "RGPV";
}

public class Statickeyword {


    public class Main {
        public static void main(String[] args) {

            Student s1 = new Student();
            Student s2 = new Student();

            s1.name = "Rahul";
            s2.name = "Sanjana";

            System.out.println(s1.college);
            System.out.println(s2.college);
        }
    }
}
