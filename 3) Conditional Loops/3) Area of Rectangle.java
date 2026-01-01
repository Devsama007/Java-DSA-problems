import java.util.Scanner;

public class Main
{
    
    public static double areaRect(double l, double b) {
        return l * b;
    }
    
	public static void main(String[] args) {
	    Scanner sc = new Scanner(System.in);
	    
		System.out.print("Enter the Length: ");
		double l = sc.nextDouble();
		
		System.out.print("Enter the Bredth: ");
		double b =  sc.nextDouble();
		
		System.out.print("Area of Rectangle: " + areaRect(l, b));
	}
}