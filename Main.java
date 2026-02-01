
public class Main {
    public static void main(String[] args) {
        String str1="Java String";
        int result=str1.indexOf('S');
        System.out.println(result);

        result=str1.compareTo("Java String");
        System.out.println(result);

        result=str1.compareToIgnoreCase("JAVA STRING");
        System.out.println(result);




    }
}
