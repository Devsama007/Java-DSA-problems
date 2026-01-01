import java.util.Scanner;

public class Main
{
    
    public static double periRect(double l, double w) {
        return 2 * (l + w);
    }
    
	public static void main(String[] args) {
	    Scanner sc = new Scanner(System.in);
	    
		System.out.print("Enter the length: ");
		
		double l = sc.nextDouble();
		
		System.out.print("Enter the width: ");
		
		double w = sc.nextDouble();
		
		System.out.println("Perimeter of Rectangle: " + periRect(l, w));
	}
}