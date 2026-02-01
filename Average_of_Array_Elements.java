import java.util.Scanner;
@SuppressWarnings("resource")

public class Average_of_Array_Elements {
    public static void main(String[] args) {
        
        Scanner scanner=new Scanner(System.in);

        int n;
        int sum=0;
        double avg;

        System.out.print("Enter number of elements: ");
        n=scanner.nextInt();
        
        int[] arr = new int[n];

        System.out.print("Enter elements: ");
        for(int i=0;i<n;i++){
            arr[i]=scanner.nextInt();
        }

        for(int i=0;i<n;i++){
            sum=sum+arr[i];
        }

        avg=(double)sum/n;

        System.out.print("Average of array elements: "+avg);
    }
}
