import java.util.Scanner;
@SuppressWarnings("resource")

public class Max_element_in_an_Array {
    public static void main(String[] args) {
        
        Scanner scanner=new Scanner(System.in);

        int n;

        System.out.print("Enter number of elements: ");
        n=scanner.nextInt();
        
        int[] arr=new int[n];

        System.out.print("Enter elements: ");
        for(int i=0;i<n;i++){
            arr[i]=scanner.nextInt();
        }

        int max=arr[0];
        
        for(int i=0;i<n;i++){
            if(arr[i]>max){
                max=arr[i];
            }
        }

        System.out.println("The max value in the array is: "+max);
        
    }
}
