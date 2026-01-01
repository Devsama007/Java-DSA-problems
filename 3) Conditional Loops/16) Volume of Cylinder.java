import java.util.Scanner;

public class Main
{
    
    static double volOfCylinder(double r, double h) {
        return 3.14159 * r * r * h;
    }
    
	public static void main(String[] args) {
	    Scanner sc = new Scanner(System.in);
	    
		System.out.print("Enter Radius: ");
		double r = sc.nextDouble();
		
		System.out.print("Enter Height: ");
		double h = sc.nextDouble();
		
		System.out.println("Volume of Cylinder: " + volOfCylinder(r, h) + " cubic.units");
	}
}