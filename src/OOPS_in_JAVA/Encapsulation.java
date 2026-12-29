package OOPS_in_JAVA;

public class Encapsulation {

    static class Student {

        // Private data members
        private String name;
        private int age;
        private int rollNo;

        // Setter methods
        public void setName(String name) {
            this.name = name;
        }

        public void setAge(int age) {
            if (age > 0) {
                this.age = age;
            } else {
                System.out.println("Invalid age!");
            }
        }

        public void setRollNo(int rollNo) {
            this.rollNo = rollNo;
        }

        // Getter methods
        public String getName() {
            return name;
        }

        public int getAge() {
            return age;
        }

        public int getRollNo() {
            return rollNo;
        }

        // Display method
        public void display() {
            System.out.println("Name: " + name);
            System.out.println("Age: " + age);
            System.out.println("Roll No: " + rollNo);
        }
    }

    public static void main(String[] args) {

        Student s1 = new Student();

        s1.setName("sanjana");
        s1.setAge(20);
        s1.setRollNo(101);

        s1.display();

        System.out.println("Student Name: " + s1.getName());
        System.out.println("Student Age: " + s1.getAge());
    }
}