import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        /**Taking user input for all Triangle and GeometricObject data fields*/
        Scanner input = new Scanner(System.in);
        System.out.println("Enter value for side1: ");
        double side1 = input.nextDouble();
        System.out.println("Enter value for side2: ");
        double side2 = input.nextDouble();
        System.out.println("Enter value for side3: ");
        double side3 = input.nextDouble();
        System.out.println("Enter a color: ");
        input.nextLine();
        String color = input.nextLine();
        System.out.println("Is the Triangle filled (Enter True or False): ");
        boolean isFilled = input.nextBoolean();
        Triangle testTriangle = new Triangle(side1,side2,side3);
        testTriangle.setColor(color);
        testTriangle.setFilled(isFilled);
        /**Printing out all information related to the Triangle (toString wasn't required)*/
        System.out.println(testTriangle);
        System.out.println("Area: " + testTriangle.getArea());
        System.out.println("Perimeter: " + testTriangle.getPerimeter());
        System.out.println("Color: " + testTriangle.getColor());
        System.out.println("Is it filled?: " + testTriangle.isFilled());
    }
}
