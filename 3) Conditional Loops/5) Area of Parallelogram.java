import java.util.Scanner;

public class Main
{
    
    public static double areaParallelogram(double b, double h) {
        return b * h;
    }
    
	public static void main(String[] args) {
	    Scanner sc = new Scanner(System.in);
	    
		System.out.print("Enter the base b: ");
		double b = sc.nextDouble();
		
		System.out.print("Enter the height h: ");
		double h = sc.nextDouble();
		
		System.out.print("Area of Parallelogram: " + areaParallelogram(b, h));
	}
}