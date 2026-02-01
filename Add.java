import java.util.Scanner;
@SuppressWarnings("resource")

public class Add {
    static int add(int a,int b){
    return a+b;
}

    public static void main(String[] args) {
        
        Scanner scanner=new Scanner(System.in);

        int a,b;

        System.out.print("Enter two integers: ");
        a=scanner.nextInt();
        b=scanner.nextInt();

        int sum=add(a,b);
        System.out.print("Sum= "+sum);
    }
}
