import java.util.Scanner;
@SuppressWarnings("resource")

public class Login{
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        String username;
        String password;

        System.out.print("Enter username: ");
        username = scanner.nextLine();

        System.out.print("Enter password: ");
        password = scanner.nextLine();

        if (username.equals("admin") && password.equals("1234")) {
            System.out.println("Login successful");
        } else {
            System.out.println("Access denied");
        }
    }
}
