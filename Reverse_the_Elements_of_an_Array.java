import java.util.Scanner;
@SuppressWarnings("resource")

public class Reverse_the_Elements_of_an_Array {
    public static void main(String[] args) {
        
        Scanner scanner=new Scanner(System.in);

        int n;

        System.out.print("Enter number of elements: ");
        n=scanner.nextInt();
        
        int[] arr = new int[n];

        System.out.print("Enter elements: ");
        for(int i=0;i<n;i++){
            arr[i]=scanner.nextInt();
        }

        System.out.print("Reversed order: ");

        for(int i=n-1;i>=0;i--){
            System.out.print(arr[i]+" ");
        }
    }
}
