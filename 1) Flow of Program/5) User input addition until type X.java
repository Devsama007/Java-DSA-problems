import java.util.Scanner;

public class Main
{
	public static void main(String[] args) {
	    Scanner sc = new Scanner(System.in);
	    
	    int sum = 0;
	    
	    System.out.println("Enter numbers (type 'X' to stop):");
	    
	    while(true) {
	        String input = sc.next();
	        
	        if(input.equals("X")) {
	            break;
	        }
	        
	        int num = Integer.parseInt(input);
	        
	        sum = sum + num;
	    }
	    
		System.out.println("Sum of all numbers: " + sum);
	}
}