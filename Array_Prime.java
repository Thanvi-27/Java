import java.util.Scanner;
@SuppressWarnings("resource")

public class Array_Prime {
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

        for(int i=0;i<n;i++){
            int count=0;
            int num=arr[i];

            for(int j=1;j<=num;j++){
                if(num%j==0){
                count++;
               }           
            }
            if(count==2){
            System.out.println(arr[i]);
            }
        }
        
    }
}