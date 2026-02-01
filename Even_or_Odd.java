import java.util.Scanner;
@SuppressWarnings("resource")

public class Even_or_Odd {
    public static void main(String[] args) {

        Scanner scanner=new Scanner(System.in);

        int num;

        System.out.print("Enter a number: ");
        num=scanner.nextInt();

        if(num%2==0){
            System.out.printf("The number %d is Even",num);
        }
        else{
             System.out.printf("The number %d is Odd",num);
        }
    }
}
