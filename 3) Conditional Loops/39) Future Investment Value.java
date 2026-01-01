import java.util.Scanner;

public class Main
{

	static double futureVal(double p, double r, double n, double t) {
	    double rate = r / 100;
	    double deno = (1 + (rate / n));
	    double power = n * t;
	    
	    double ans = Math.pow(deno, power);
	    
	    return p * ans;
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Principal Amt: ");
		double p = sc.nextDouble();
		
		System.out.print("Annual Interest (in %): ");
		double r = sc.nextDouble();
		
		System.out.print("No. of times Interest applied: ");
		double n = sc.nextDouble();
		
		System.out.print("Time (in Years): ");
		double t =sc.nextDouble();
		
		System.out.printf("Future Value: %.2f " , futureVal(p, r, n, t));
	}
}