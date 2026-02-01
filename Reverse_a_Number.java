import java.util.Scanner;
@SuppressWarnings("resource")

public class Reverse_a_Number {
    public static void main(String[] args){

        Scanner scanner=new Scanner(System.in);

        int num;
        int rev=0;

        System.out.print("Enter a number: ");
        num=scanner.nextInt();

        while(num>0){
            int rem=num%10;
            rev=rev*10+rem;
            num=num/10;
        }

        System.out.print("Reversed number: "+rev);
             
    }
}
