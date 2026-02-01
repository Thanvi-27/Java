import java.util.Scanner;
@SuppressWarnings("resource")

class Rectangle{

    int width;
    int height;

    Rectangle(int w,int h){
        width=w;
        height=h;
    }

    int area(){
        return width*height;
    }
}

public class Rectangle_Class_Area_Method {
    public static void main(String[] args) {
        
        Scanner scanner=new Scanner(System.in);

        System.out.print("Enter width: ");
        int width=scanner.nextInt();

        System.out.print("Enter height: ");
        int height = scanner.nextInt();

        Rectangle rect=new Rectangle(width,height);

        System.out.println("Area of rectangle: "+rect.area());
    }
}
