import java.util.Scanner;

public class Main
{
	public static void main(String[] args) {
	    Scanner sc = new Scanner(System.in);
	    
	    int sum = 0;
	    
		System.out.println("Enter the numbers (Enter '0' to stop): ");
		
		while(true) {
		    int num = sc.nextInt();
		    
		    if(num == 0) {
		        break;
		    }
		    sum = sum + num;
		}
		System.out.println("Sum of all digits: " + sum);
	}
}