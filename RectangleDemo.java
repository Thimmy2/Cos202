import java.util.Scanner;

public class RectangleDemo {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        System.out.print("Enter width: ");
        double width = input.nextDouble();
        
        System.out.print("Enter height: ");
        double height = input.nextDouble();
        
        Rectangle rect = new Rectangle(width, height);
        rect.displayDetails();
        
        input.close();
    }
}

class Rectangle {
    double width;
    double height;
    
    Rectangle(double width, double height) {
        this.width = width;
        this.height = height;
    }
    
    void displayDetails() {
        double area = width * height;
        double perimeter = 2 * (width + height);
        System.out.println("Width: " + width);
        System.out.println("Height: " + height);
        System.out.println("Area: " + area);
        System.out.println("Perimeter: " + perimeter);
    }
}
