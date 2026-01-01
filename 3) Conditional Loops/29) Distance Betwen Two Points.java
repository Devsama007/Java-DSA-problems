import java.util.Scanner;

public class Main
{
    
    public static double distFormula(double X1, double X2, double Y1, double Y2) {
        double X = Math.pow((X2 - X1), 2);
        double Y = Math.pow((Y2 - Y1), 2);
        
        return Math.sqrt(X + Y);
    }
    
	public static void main(String[] args) {
	    Scanner sc = new Scanner(System.in);
	    
		System.out.print("Enter X1: ");
		double X1 = sc.nextDouble();
		
		System.out.print("Enter Y1: ");
		double Y1 = sc.nextDouble();
		
		System.out.print("Enter X2: ");
		double X2 = sc.nextDouble();
		
		System.out.print("Enter Y2: ");
		double Y2 = sc.nextDouble();
		
		System.out.println("Distance between two points: " + distFormula(X1, X2, Y1, Y2));
	}
}