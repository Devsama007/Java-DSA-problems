import java.util.Scanner;

public class Main
{
    
    static double volOfCone(double r, double h) {
        return (3.14159 * r * r * h) / 3;
    }
    
	public static void main(String[] args) {
	    Scanner sc = new Scanner(System.in);
	    
		System.out.print("Enter the radius: ");
		double r =  sc.nextDouble();
		
		System.out.print("Enter the height: ");
		double h = sc.nextDouble();
		
		System.out.println("Volume of Cone: " + volOfCone(r, h) + " cubic.units");
	}
}