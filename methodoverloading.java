class student{
    String name;
}
public class methodoverloading {
    static void changename(student s){
        s.name = "John";
    }

    public static void main(String[] args) {
        student s1 = new student();
        s1.name = "Alice";
        System.out.println("Before change: " + s1.name);
        changename(s1);
        System.out.println("After change: " + s1.name);
    }
}