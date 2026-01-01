import java.util.Scanner;

public class Main
{
    
    static double volOfPrism(double b, double h, double l) {
        return (b * h * l) / 2;
    }
    
	public static void main(String[] args) {
	    Scanner sc = new Scanner(System.in);
	    
		System.out.print("Enter base edge: ");
		double b = sc.nextDouble();
		
		System.out.print("Enter height: ");
		double h = sc.nextDouble();
		
		System.out.print("Enter length: ");
		double l = sc.nextDouble();
		
		System.out.println("Volume of Prism: " + volOfPrism(b, h, l) + " cubic.units");
	}
}