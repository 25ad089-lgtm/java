public class Student {

    int rollNo;
    String name;
    int age;
    String department;

   
    void display() {
        System.out.println("Student Details");
        System.out.println("Roll Number: " + rollNo);
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Department: " + department);
    }

    public static void main(String[] args) {

        
        Student s1 = new Student();

        
        s1.rollNo = 101;
        s1.name = "Shahin";
        s1.age = 20;
        s1.department = "Computer Science";

        // Calling instance method
        s1.display();
    }
}