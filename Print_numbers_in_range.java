import java.util.Scanner;
@SuppressWarnings("resource")

public class Print_numbers_in_range {
    public static void main(String[] args) {

        Scanner scanner=new Scanner(System.in);

        int n;

        System.out.print("Enter a number: ");
        n=scanner.nextInt();

        for(int i=1;i<=n;i++){
            System.out.print(i+" ");
        }
    }
}
