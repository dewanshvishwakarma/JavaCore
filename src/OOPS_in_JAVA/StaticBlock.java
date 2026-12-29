package OOPS_in_JAVA;

public class StaticBlock {
    class Student {

        static String college;

        static {
            college = "RGPV";
            System.out.println("Static block executed");
        }
    }

    public class Main {
        public static void main(String[] args) {

            System.out.println(Student.college);
        }
    }
}
