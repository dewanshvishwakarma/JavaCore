package OOPS_in_JAVA;

public class oops_demo {

     static class  Student{
        String name;
        int age;
        int roll;
        String collage;

        void MarkAttendance(){
            System.out.println("Attendance was marked " + name);
        }

        void display(){
            System.out.println(name + "," + age + " ," + roll + " ," + collage);
        }
    }

    public static void main(String[] args) {
        Student s1=new Student();
        s1.name="sanjana";
        s1.collage="piparia";
        s1.age=20;
        s1.roll=206;

        s1.MarkAttendance();
        s1.display();
    }
}
