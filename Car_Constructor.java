import java.util.Scanner;
@SuppressWarnings("resources")

class Car{

    String brand;
    int speed;

    Car(String b,int s){
        brand=b;
        speed=s;
    }

    void displayDetails(){
        System.out.println("Car Details: ");
        System.out.println("Brand = "+brand);
        System.out.println("Speed = "+speed+"km/h");
    }
}

public class Car_Constructor {
    public static void main(String[] args) {
        
        Scanner scanner=new Scanner(System.in);

        System.out.print("Enter car brand: ");
        String brand=scanner.nextLine();

        System.out.print("Enter car speed: ");
        int speed=scanner.nextInt();

        Car car=new Car(brand,speed);

        car.displayDetails();
    }
}
