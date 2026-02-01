import java.util.Scanner;
@SuppressWarnings("resources")

class Student{

    String name;
    int age;

    Student(String n,int a){
        name=n;
        age=a;
    }
}

public class Student_Constructor {
    public static void main(String[] args) {
        
        Scanner scanner=new Scanner(System.in);

        System.out.print("Enter name: ");
        String name=scanner.nextLine();

        System.out.print("Enter age: ");
        int age=scanner.nextInt();

        Student student=new Student(name,age);

        System.out.println("Student Details: ");
        System.out.println("Name = "+student.name);
        System.out.println("Age = "+student.age);
    }
}
