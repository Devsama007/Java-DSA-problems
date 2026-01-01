import java.util.Scanner;

public class Main
{
    
    public static double periRhombus(double a) {
        return 4 * a;
    }
    
	public static void main(String[] args) {
	    Scanner sc = new Scanner(System.in);
	    
		System.out.print("Enter the side of rhombus: ");
		double a = sc.nextDouble();
		
		System.out.println("Perimeter of rhombus: " + periRhombus(a) + " units");
	}
}