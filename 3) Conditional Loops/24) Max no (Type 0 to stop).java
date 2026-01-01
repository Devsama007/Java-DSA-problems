import java.util.Scanner;

public class Main
{
	public static void main(String[] args) {
	    Scanner sc = new Scanner(System.in);
	    
	    int max = Integer.MIN_VALUE;
	    
		System.out.println("Enter the numbers (Enter '0' to stop): ");
		
		while(true) {
		    int num = sc.nextInt();
		    
		    if(num == 0) {
		        break;
		    }
		    
		    if(num > max) {
		        max = num;
		    }
		}
		System.out.println("Max Integer is: " +  max);
	}
}