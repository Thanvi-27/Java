import java.util.Scanner;
@SuppressWarnings("resource")

public class Method_Max_in_Array {
    static int findMax(int[] arr){

        int max=arr[0];

        for(int i=0;i<arr.length;i++){
            if(arr[i]>max){
                max=arr[i];
            }
        }
        return max;
    }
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

        int res=findMax(arr);

        System.out.print("Maximum value in array: "+res);
    }
}
