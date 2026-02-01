import java.util.Scanner;
@SuppressWarnings("resources")

class Book{

    String title;
    double price;

    Book(String t, double p){
        title=t;
        price=p;
    }
}

public class Book_Constructor {
    public static void main(String[] args) {
        
        Scanner scanner=new Scanner(System.in);

        System.out.print("Enter book title: ");
        String title=scanner.nextLine();

        System.out.print("Enter price: ");
        double price=scanner.nextDouble();

        Book book=new Book(title,price);

        System.out.println("Book Information: ");
        System.out.println("Title = "+book.title);
        System.out.println("Price = "+book.price);
    }
}
