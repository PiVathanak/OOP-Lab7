package Lab7;

import java.util.Scanner;

abstract class shapeArea{
	abstract double calcuateRectangleArea(double width, double height);
	abstract double calculateCircleArea(double radius);
	abstract double calcuaterTriangleArea(double a, double b,double c);
	abstract double calculateTriangleArea(double base,double height);
	abstract double calculateSemicircleArea(double radius);
	abstract double calculateSectorArea(double radius, double angle);
}
class shape extends shapeArea{

	@Override
	double calcuateRectangleArea(double width, double height) {
		// TODO Auto-generated method stub
		return width*height;
	}

	@Override
	double calculateCircleArea(double radius) {
		// TODO Auto-generated method stub
		return Math.PI*radius*radius;
	}

	@Override
	double calcuaterTriangleArea(double a, double b, double c) {
		// TODO Auto-generated method stub
		double s = (a+b+c)/2;
		return Math.sqrt(s*(s-a)*(s-b)*(s-c));
	}

	@Override
	double calculateTriangleArea(double base, double height) {
		// TODO Auto-generated method stub
		return (base*height)/2;
	}

	@Override
	double calculateSemicircleArea(double radius) {
		// TODO Auto-generated method stub
		return (Math.PI*radius*radius)/2;
	}

	@Override
	double calculateSectorArea(double radius, double angle) {
		// TODO Auto-generated method stub
		return radius*radius*(angle/2);
	}
	
}
public class Ex1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
        shape shape = new shape();
        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("==== Shape Area Calculation ===");
            System.out.println("1.  Rectangle");
            System.out.println("2.  Circle");
            System.out.println("3.  Triangle (three sides)");
            System.out.println("4.  Triangle (base and height)");
            System.out.println("5.  Semi circle");
            System.out.println("6.  Sector");
            System.out.println("7.  Quit");
            System.out.print("Choose an opt: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter width: ");
                    double width = sc.nextDouble();
                    System.out.print("Enter height: ");
                    double height = sc.nextDouble();
                    System.out.printf("Rectangle Area = %.2f%n", shape.calcuateRectangleArea(width, height));
                    break;

                case 2:
                    System.out.print("Enter radius: ");
                    double r1 = sc.nextDouble();
                    System.out.printf("Circle Area = %.2f%n", shape.calculateCircleArea(r1));
                    break;

                case 3:
                    System.out.print("Enter side a: ");
                    double a = sc.nextDouble();
                    System.out.print("Enter side b: ");
                    double b = sc.nextDouble();
                    System.out.print("Enter side c: ");
                    double c = sc.nextDouble();
                    System.out.printf("Triangle Area = %.2f%n", shape.calcuaterTriangleArea(a, b, c));
                    break;

                case 4:
                    System.out.print("Enter base: ");
                    double base = sc.nextDouble();
                    System.out.print("Enter height: ");
                    double h = sc.nextDouble();
                    System.out.printf("Triangle Area = %.2f%n", shape.calculateTriangleArea(base, h));
                    break;

                case 5:
                    System.out.print("Enter radius: ");
                    double r2 = sc.nextDouble();
                    System.out.printf("Semicircle Area = %.2f%n", shape.calculateSemicircleArea(r2));
                    break;

                case 6:
                    System.out.print("Enter radius: ");
                    double r3 = sc.nextDouble();
                    System.out.print("Enter angle (degrees): ");
                    double angle = sc.nextDouble();
                    System.out.printf("Sector Area = %.2f%n", shape.calculateSectorArea(r3, Math.toRadians(angle)));
                    break;

                case 7:
                    System.out.println("Goodbye!");
                    break;

                default:
                    System.out.println("Invalid option! Please choose 1-7.");
            }

            System.out.println();

        } while (choice != 7);

        sc.close();
    }

}
