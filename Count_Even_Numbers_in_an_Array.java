import java.util.Scanner;
@SuppressWarnings("resource")

public class Count_Even_Numbers_in_an_Array {
    public static void main(String[] args) {
        
        Scanner scanner=new Scanner(System.in);
    
        int n;
        int count=0;

        System.out.print("Enter number of elements: ");
        n=scanner.nextInt();
            
        int[] arr=new int[n];

        System.out.print("Enter elements: ");
        for(int i=0;i<n;i++){
            arr[i]=scanner.nextInt();
        }

        for(int i=0;i<n;i++){
            if(arr[i]%2==0){
                count++;
            }
        }

        System.out.print("Total even numbers: "+count);

    }
}
