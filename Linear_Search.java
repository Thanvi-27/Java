import java.util.Scanner;
@SuppressWarnings("resource")

public class Linear_Search {
    public static void main(String[] args) {
        
        Scanner scanner=new Scanner(System.in);

        System.out.print("Enter number of elements: ");
        int n=scanner.nextInt();

        int[] arr=new int[n];
        int value;
        int flag=0;

        System.out.print("Enter elements: ");
        for(int i=0;i<n;i++){
            arr[i]=scanner.nextInt();
        }

        System.out.print("Enter value to search: ");
        value=scanner.nextInt();

        for(int i=0;i<n;i++){
            if(arr[i]==value){
                System.out.print("Value found at index: "+i);
                flag=1;
                break;
            }
        }
        if(flag==0){
           System.out.println("Value not found");
        }
    }
}
