package OOPS_in_JAVA;

public class FinalKeyword {
    class Sudent {
        final int age = 20;

        void display() {
            System.out.println(age);
            // age = 25; // Error
        }
    }


    class Parent {
        final void display() {
            System.out.println("Parent class method");
        }
    }

    class Child extends Parent {
        // Cannot override display()
    }


    final class Student {
        void display() {
            System.out.println("Hello");
        }
    }

    // Error: Cannot inherit from final class
//    class Child extends Student {
//    }


}
