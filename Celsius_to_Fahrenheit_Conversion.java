import java.util.Scanner;
@SuppressWarnings("resource")

public class Celsius_to_Fahrenheit_Conversion {
    static double toFahrenheit(double celsius){
        return (celsius*9/5)+32;
    }

    public static void main(String[] args) {
        Scanner scanner=new Scanner(System.in);

        System.out.print("Enter temperature in Celsius: ");
        double celsius=scanner.nextDouble();

        double fahrenheit=toFahrenheit(celsius);

         System.out.println("Temperature in Fahrenheit: " + fahrenheit);
    }
}
