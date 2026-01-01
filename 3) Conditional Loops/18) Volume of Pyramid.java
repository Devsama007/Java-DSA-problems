import java.util.Scanner;

public class Main
{
    
    public static double area1(double l, double w, double h) {
        return (l * w * h) / 3;
    }
    
    public static double area2(double a, double h) {
        return (a * a * h) / 3;
    }
    
	public static void main(String[] args) {
	    Scanner sc = new Scanner(System.in);
	    
		System.out.print("Enter the type of Pyramid (Rectangle, Square): ");
		String type = sc.next();
		
		if(type.equals("Rectangle")) {
		    
		    System.out.print("Enter Length: ");
		    double l = sc.nextDouble();
		    
		    System.out.print("Enter Width: ");
		    double w = sc.nextDouble();
		    
		    System.out.print("Enter Height: ");
		    double h = sc.nextDouble();
		    
		    System.out.println("Volume of Rectangle Pyramid: " + area1(l, w, h) + " cubic.units");
		}
		
		if(type.equals("Square")) {
		    
		    System.out.print("Enter Side: ");
		    double a = sc.nextDouble();
		    
		    System.out.print("Enter Height: ");
		    double h = sc.nextDouble();
		    
		    System.out.println("Volume of Square Pyramid: " + area2(a, h) + " cubic.units");
		}
	}
}