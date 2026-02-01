import java.util.Scanner;
@SuppressWarnings("resource")

public class Max_Product {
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

        int prod=0;
        int index1=0;
        int index2=0;
        int value1=0;
        int value2=0;

        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                if(arr[i]*arr[j]>prod){
                    prod=arr[i]*arr[j];
                    index1=i;
                    index2=j;
                    value1=arr[i];
                    value2=arr[j];

                }
            }
        }
        System.out.println("Max product is: "+prod);
        System.out.println("Max value found at indexes: "+index1+" , "+index2);
        System.out.println("Max value found for values: "+value1+" , "+value2);       
    }
    
}
