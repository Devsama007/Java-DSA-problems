import java.util.Scanner;

public class Main
{
    
    static double csaCylinder(double r, double h) {
        return 2 * 3.14159 * r * h;
    }
    
	public static void main(String[] args) {
	    Scanner sc = new Scanner(System.in);
	    
		System.out.print("Enter Radius: ");
		double r = sc.nextDouble();
		
		System.out.print("Entr Height: ");
		double h = sc.nextDouble();
		
		System.out.println("Curved Surface Area of Cylinder: " + csaCylinder(r, h) + " units");
	}
}