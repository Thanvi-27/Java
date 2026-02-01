import java.util.Scanner;
@SuppressWarnings("resource")

public class Integer_Digit_Counter {
    public static void main(String[] args) {
        
        Scanner scanner=new Scanner(System.in);

        int num;
        int count=0;

        System.out.print("Enter a number: ");
        num=scanner.nextInt();

        int temp=num;

        while(temp>0){
            count++;
            temp=temp/10;
        }
        System.out.println("Total digits: "+count);
    }
    
}
