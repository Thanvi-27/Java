import java.util.Scanner;
@SuppressWarnings("resource")

public class Weight_Converter {
    public static void main(String[] args) {

        Scanner scanner=new Scanner(System.in);
        
        double weight;
        double newWeight;
        int choice;

        System.out.println("Weight Conversion Program");
        System.out.println("1: Convert lbs to kgs");
        System.out.println("2: Convert kgs to lbs");

        System.out.print("Choose an option: ");
        choice=scanner.nextInt();

        switch (choice) {
            case 1 -> {
                System.out.print("Enter the weight in lbs: ");
                weight=scanner.nextDouble();
                newWeight=weight * 0.453592;
                System.out.printf("The new weigh in kgs is: %.1f",newWeight);
            }
            case 2 -> {
                System.out.print("Enter the weight in kgs: ");
                weight=scanner.nextDouble();
                newWeight=weight * 2.20462;
                System.out.printf("The new weigh in lbs is: %.1f",newWeight);
            }
            default -> System.out.println("That was not a valid choice");
        }
    }   
}
