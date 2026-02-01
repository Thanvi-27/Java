import java.util.Scanner;
@SuppressWarnings("resource")

public class Printing_Elements_of_Static_Array {

    static int[] arr;
    
    static void printArray(){

        System.out.print("Array Elements: ");

        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }
    }

    public static void main(String[] args) {

        Scanner scanner=new Scanner(System.in);

        int n;

        System.out.print("Enter number of elements: ");
        n=scanner.nextInt();

        arr=new int[n];
        
        System.out.print("Enter elements: ");
        for(int i=0;i<n;i++){
            arr[i]=scanner.nextInt();    
        }

        printArray();
    }
}
