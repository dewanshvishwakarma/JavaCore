package OOPS_in_JAVA;

     class Parent {
        int age = 40;


         Parent() {
             System.out.println("Parent Constructor");
         }

         void display() {
             System.out.println("Parent class method");
         }
    }
    class Child extends Parent {
        int age = 20;


        Child() {
            super(); // call the parent class constructor
            System.out.println("Child Constructor");
        }

        void display() {
            System.out.println(age);
            System.out.println(super.age);
        }


        void display2() {
            super.display();
            System.out.println("Child class method");
        }
    }
public class SuperKeyword {
        public static void main(String[] args) {
            Child obj = new Child();
//            obj.display2();

    }
}
