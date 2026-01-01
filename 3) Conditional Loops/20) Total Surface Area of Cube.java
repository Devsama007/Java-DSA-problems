import java.util.Scanner;

public class Main
{
    
    public static double tsaCube(double a) {
        return 6 * a * a;
    }
    
	public static void main(String[] args) {
	    Scanner sc = new Scanner(System.in);
	    
		System.out.print("Enter side of cube: ");
		double a = sc.nextDouble();
		
		System.out.println("Total Surface Area of Cube: " + tsaCube(a) + " cubic.units");
	}
}