import java.util.Scanner;

public class Main
{
    
    public static double compInterest(double p, double r, double n, double t) {
        double power = n * t;
        
        double base = p * (1 + (r / n));
        
        return (double) Math.pow(base, power);
    }
    
	public static void main(String[] args) {
	    Scanner sc = new Scanner(System.in);
	    
		System.out.print("Initial Principal Amount: ");
		double p = sc.nextDouble();
		
		System.out.print("Annual Interest Rate: ");
		double r = sc.nextDouble();
		
		System.out.print("No. of times Interest Compounded: ");
		double n = sc.nextDouble();
		
		System.out.print("No. of Years: ");
		double t = sc.nextDouble();
		
		System.out.println("Compound Interest: " + compInterest(p, r, n, t));
	}
}