import java.util.Scanner;
@SuppressWarnings("resource")

public class Largest_of_Three_Numbers  {
    public static void main(String[] args) {

        Scanner scanner=new Scanner(System.in);

        int a,b,c;

        System.out.print("Enter three integers: ");
        a=scanner.nextInt();
        b=scanner.nextInt();
        c=scanner.nextInt();

        if(a>b&&a>c){
            System.out.println("The largest number among the three is: "+a);
        }

        else if(b>a&&b>c){
            System.out.println("The largest number among the three is: "+b);
        }

        else{
            System.out.println("The largest number among the three is: "+c);
        }

    }
    
}
