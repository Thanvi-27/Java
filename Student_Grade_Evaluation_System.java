import java.util.Scanner;
@SuppressWarnings("resource")

public class Student_Grade_Evaluation_System {
    public static void main(String[] args) {

        Scanner scanner=new Scanner(System.in);

        int score;

        System.out.print("Enter score: ");
        score=scanner.nextInt();

        if(score>=90&&score<=100){
            System.out.println("Your grade is: A");
        }

        else if(score>=80&&score<=89){
            System.out.println("Your grade is: B");
        }

        else if(score>=70&&score<=79){
            System.out.println("Your grade is: C");
        }

         else if(score>=60&&score<=69){
            System.out.println("Your grade is: D");
        }
        
        else{
            System.out.println("Your grade is: E");
        }
        
    }
}
