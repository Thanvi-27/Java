import java.util.Scanner;
@SuppressWarnings("resource")

public class Static_Balance_Bank_Account {
    
    static int balance=0;

    static void deposit(int amount){
        balance=balance+amount;
    }
   
    static void withdraw(int amount){
        balance=balance-amount;
    }

    public static void main(String[] args) {
        
        Scanner scanner=new Scanner(System.in);

        System.out.print("Enter deposit amount: ");
        int depositamount=scanner.nextInt();

        System.out.print("Enter withdrawl amount: ");
        int withdrawamount=scanner.nextInt();

        deposit(depositamount);
        withdraw(withdrawamount);

        System.out.println("Final account balance: "+balance);

    }
}
