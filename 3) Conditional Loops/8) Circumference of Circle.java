import java.util.Scanner;

public class Main
{
    
    public static double circumference(double r) {
        return 2 * 3.14159 * r;
    }
    
	public static void main(String[] args) {
	    Scanner sc = new Scanner(System.in);
	    
		System.out.print("Enter the radius of Circle: ");
		
		double r = sc.nextDouble();
		
		System.out.print("Circumference of Circle is: " + circumference(r) + " units");
	}
}