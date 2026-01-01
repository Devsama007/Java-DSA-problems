import java.util.Scanner;

public class Main
{
    
    public static double volOfSphere(double r) {
        return (4 * 3.14159 * Math.pow(r, 3)) / 3;
    }
    
	public static void main(String[] args) {
	    Scanner sc = new Scanner(System.in);
	    
		System.out.print("Enter the Radius: ");
		double r = sc.nextDouble();
		
		System.out.println("Volume of Sphere " + volOfSphere(r) +  " cubic.units");
	}
}