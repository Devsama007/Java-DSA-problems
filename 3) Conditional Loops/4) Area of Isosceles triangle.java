import java.util.Scanner;

public class Main
{
    
    public static double isoscelesTri(double a, double b) {
        return b / 2 * Math.sqrt((a * a) - (b * b) / 4);
    }
    
	public static void main(String[] args) {
	    Scanner sc = new Scanner(System.in);
	    
	    System.out.print("Enter the length a: ");
	    double a = sc.nextDouble();
	    
	    System.out.print("Enter the base b: ");
	    double b = sc.nextDouble();
	    
		System.out.println("Area of Isosceles Traingle is: " + isoscelesTri(a, b));
	}
}