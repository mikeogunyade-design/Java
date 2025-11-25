import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        // your code here
        Scanner keyBoard = new Scanner(System.in);
        System.out.println("Calculating Area of Rectangle: ");
        System.out.print("Enter Width:");
        float w = keyBoard.nextFloat();
        System.out.print("Enter Height: ");
        float h = keyBoard.nextFloat();

        Rectangle rct = new Rectangle(w,h);

        rct.draw();
        System.out.println("Area: " + rct.calculateArea());


        System.out.println("Calculating Area of Circle: ");
        System.out.print("Enter radius:");
        float r = keyBoard.nextFloat();
        Circle cr = new Circle(r);
        cr.draw();
        System.out.println("Area: " + cr.calculateArea());

        System.out.println("Calculating perimeter of Rectangle: ");
        System.out.print("Enter Width:");
        w = keyBoard.nextFloat();
        System.out.print("Enter height: ");
        h = keyBoard.nextFloat();

        Rectangle rct2 = new Rectangle(w, h);
        rct2.draw();
        System.out.println("Perimeter: " + rct2.calculatePerimeter());

        System.out.println("Calculating Perimeter of Circle: ");
        System.out.print("Enter radius:");
        r = keyBoard.nextFloat();
        Circle cr2 = new Circle(r);
        cr2.draw();
        System.out.println("Perimeter: " + cr.calculatePerimeter());



    }
}
