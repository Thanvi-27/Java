import java.util.Scanner;
@SuppressWarnings("resource")

public class Missing_Number {
    public static void main(String[] args) {
        
        Scanner scanner=new Scanner(System.in);

        int n;
        int sum=0;
        int actualSum=0;

        System.out.print("Enter number of elements: ");
        n=scanner.nextInt();
        
        int[] arr = new int[n];

        System.out.print("Enter elements: ");
        for(int i=0;i<n;i++){
            arr[i]=scanner.nextInt();
        }

        int first=arr[0];
        int last=arr[n-1];

        for(int i=0;i<n;i++){
            sum=sum+arr[i];
        }

        for(int i=first;i<=last;i++){
            actualSum=actualSum+i;
        }

        int missingNumber=actualSum-sum;
        System.out.println(missingNumber);
    }
}
