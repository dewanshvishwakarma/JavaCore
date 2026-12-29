package OOPS_in_JAVA;

     class Parent {
        int age = 40;
    }
    class Child extends Parent {
        int age = 20;

        void display() {
            System.out.println(age);
            System.out.println(super.age);
        }
    }
public class SuperKeyword {
        public static void main(String[] args) {
            Child obj = new Child();
            obj.display();

    }
}
