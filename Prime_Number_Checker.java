import java.util.Scanner;
@SuppressWarnings("resource")

public class Prime_Number_Checker{
    static boolean isPrime(int n){
        int count=0;

        if(n<=1){
            return false;
        }
        
        for(int i=1;i<=n;i++){
            if(n%i==0){
                count++;
            }
        }
        return count==2;
    }

    public static void main(String[] args) {
        
        Scanner scanner=new Scanner(System.in);

        int n;

        System.out.print("Enter a number: ");
        n=scanner.nextInt();

        if(isPrime(n)){
            System.out.println(n+" is a Prime number");
        }

        else{
            System.out.println(n+" is not a Prime number");
        }
    }   
}
