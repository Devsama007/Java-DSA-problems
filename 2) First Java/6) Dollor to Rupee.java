import java.util.Scanner;

public class Main
{
	public static void main(String[] args) {
	    Scanner sc = new Scanner(System.in);
	    
	    System.out.print("Enter the amount (in ₹ ): ");
	    
	    double amount = sc.nextDouble();
	    
	    double ans = amount / 85.91;
	    
		System.out.printf("Amount (in $) : %.2f%n " , ans);
		
	}
}