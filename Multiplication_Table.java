import java.util.Scanner;
@SuppressWarnings("resource")

public class Multiplication_Table {
    public static void main(String[] args) {
        
        Scanner scanner=new Scanner(System.in);

        int num;

        System.out.print("Enter a number: ");
        num=scanner.nextInt();

        for(int i=1;i<=10;i++){
            int result=num*i;
            System.out.printf("%d * %d = %d\n",num,i,result);

        }
    }
}
