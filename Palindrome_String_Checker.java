import java.util.Scanner;
@SuppressWarnings("resource")

public class Palindrome_String_Checker {
    static boolean isPalindrome(String str){
        int start=0;
        int end=str.length()-1;

        while(start<end){
            if(str.charAt(start)!=str.charAt(end)){
                return false;
            }
            start++;
            end--;
        }
        return true;       
    }

    public static void main(String[] args){

        Scanner scanner=new Scanner(System.in);

        String word;

        System.out.print("Enter a word: ");
        word=scanner.next();

        if(isPalindrome(word)){
                System.out.println("The word '"+word+"' is a palindrome");
        }
        
        else{
            System.out.println("The word '"+word+"' is not a palindrome");
        }

    }
}
