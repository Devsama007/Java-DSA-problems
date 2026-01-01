import java.util.Scanner;

public class Main
{
    
    public static double periParallelogram(double a, double b) {
        return 2 * (a + b);
    }
    
	public static void main(String[] args) {
	    Scanner sc = new Scanner(System.in);
	    
		System.out.print("Enter side a: ");
		double a = sc.nextDouble();
		
		System.out.print("Enter side b: ");
		double b = sc.nextDouble();
		
		System.out.print("Perimeter of Parallelogram: " + periParallelogram(a, b) + " units");
	}
}