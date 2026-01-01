import java.util.Scanner;

public class Main
{
    
    public static int factorial(int n) {
        
        if(n < 0) {
            return 0;
        }
        
        int fact = 1;
        for(int i = 1; i <= n; i++) {
            fact = fact * i;
        }
        return fact;
    }
    
	public static void main(String[] args) {
	    Scanner sc = new Scanner(System.in);
	    
		System.out.print("Enter the number: ");
		int n = sc.nextInt();
		
		if(factorial(n) == 0) {
		    System.out.println("Invalid! Factorial is not defined for Negative nos.");
		} else {
		System.out.println("Factorial of " + n + " is: " + factorial(n));
		}
	}
}