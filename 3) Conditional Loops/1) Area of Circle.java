import java.util.Scanner;

public class Main
{
    
    public static double areaOfCircle(double r) {
        return 3.14 * r * r;
    }
    
	public static void main(String[] args) {
	    Scanner sc = new Scanner(System.in);
		System.out.print("Enter the Radius of the Circle: ");
		
		double r = sc.nextDouble();
		
		System.out.print("Area of Circle is: " + areaOfCircle(r));
	}
}