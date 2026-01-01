import java.util.Scanner;

public class Main
{
    
    public static double areaTriangle(double a) {
        return 3 * a;
    }
    
	public static void main(String[] args) {
	    Scanner sc = new Scanner(System.in);
	    
		System.out.print("Enter the side of an Equilateral Triangle: ");
		double a = sc.nextDouble();
		
		System.out.print("Perimeter an Equilateral Triangle: " + areaTriangle(a) + " units");
	}
}