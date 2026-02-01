import java.util.Scanner;
@SuppressWarnings("resource")

public class Age {
    public static void main(String[] args) {

    Scanner scanner=new Scanner(System.in);

    int age;

    System.out.print("Enter your age: ");
    age=scanner.nextInt();
    
    if(age<18){
        System.out.println("You are classified as: Minor");
    }

    else if(age>=18&&age<=59){
        System.out.println("You are classified as: Adult");
    }
    
    else{
        System.out.println("You are classified as: Senior Citizen");
    }

    }
}
