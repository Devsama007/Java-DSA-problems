import java.util.Scanner;

public class Main
{
    
    public static double calSI(double P, double T, double R) {
        return (P * T * R) / 100;
    }
    
	public static void main(String[] args) {
	    Scanner sc = new Scanner(System.in);
	    
		System.out.print("Enter the Principal Amount: ");
		double P = sc.nextDouble();
		
		System.out.print("Enter the Time (in Years): ");
		double T = sc.nextDouble();
		
		System.out.print("Enter the Rate (in %): ");
		double R = sc.nextDouble();
		
		System.out.print("Simple Interest is: " + calSI(P, T, R));
	}
}