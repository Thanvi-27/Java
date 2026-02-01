import java.util.Scanner;
@SuppressWarnings("resource")

public class Continuous_Input_Until_Zero {
    public static void main(String[] args) {
        
        Scanner scanner=new Scanner(System.in);

        int num;
        int sum=0;

        while(true){
            System.out.print("Enter a number: ");
            num=scanner.nextInt();

            if(num==0){
                break;
            }
            sum=sum+num;
        }
        System.out.println("The sum of entered numbers: "+sum);

    }
    
}
