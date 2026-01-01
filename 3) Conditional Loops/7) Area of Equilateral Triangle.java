import java.util.Scanner;

public class Main
{
    
    public static double areaTriangle(double a) {
        return (Math.sqrt(3) / 4 ) * (a * a);
    }
    
	public static void main(String[] args) {
	    Scanner sc = new Scanner(System.in);
	    
		System.out.print("Enter the side of an Equilateral Traingle: ");
		
		double a = sc.nextDouble();
		
		System.out.print("Area of an Equilateral Traingle: " + areaTriangle(a) + " sq.units");
	}
}