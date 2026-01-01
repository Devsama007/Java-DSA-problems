import java.util.Scanner;

public class Main
{
	public static void main(String[] args) {
	    Scanner sc = new Scanner(System.in);
	    
	    System.out.print("Enter the two numbers: ");
	    
	    int a = sc.nextInt();
	    int b = sc.nextInt();
	    
	    System.out.print("Enter the operation: ");
	    
		String operation = sc.next();
		
		if(operation.equals("add")) {
		    System.out.println("Addition of " + a + " and " + b + " is: " + (a + b));
		}
		if(operation.equals("sub")) {
		    System.out.println("Subtraction of " + a + " and " + b + " is: " + (a - b));
		}
		if(operation.equals("mul")) {
		    System.out.println("Multiplication of " + a + " and " + b + " is: " + (a * b));
		}
		if(operation.equals("div") && b != 0) {
		    System.out.println("Division of " + a + " and " + b + " is: " + (a / b));
		} else {
		    System.out.println("Invalid! cannot be divided by 0");
		}
	}
}