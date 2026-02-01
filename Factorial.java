import java.util.Scanner;
@SuppressWarnings("resource")

public class Factorial {
    static int factorial(int n){

        int fact=1;

        for(int i=1;i<=n;i++){
            fact=fact*i;
        }
        return fact;
    }

    public static void main(String[] args) {
        
        Scanner scanner=new Scanner(System.in);

        int n;

        System.out.print("Enter a number: ");
        n=scanner.nextInt();

        int res=factorial(n);

        System.out.printf("Factorial of %d is: %d",n,res);
    }
}
