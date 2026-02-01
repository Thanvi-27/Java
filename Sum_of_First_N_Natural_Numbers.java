import java.util.Scanner;
@SuppressWarnings("resource")

public class Sum_of_First_N_Natural_Numbers  {
    public static void main(String[] args) {
        
        Scanner scanner=new Scanner(System.in);

        int n;
        int sum=0;

        System.out.print("Enter n: ");
        n=scanner.nextInt();

        for(int i=0;i<=n;i++){
            sum=sum+i;
        }

        System.out.printf("The sum of numbers from 1 to %d is: %d",n,sum);
    }
}
