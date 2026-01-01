import java.util.Scanner;

public class Main
{
	public static void main(String[] args) {
	    Scanner sc = new Scanner(System.in);
	    
		System.out.print("Enter the numbers (Enter 0 to stop): ");
		
		double sum = 0;
        int count = 0; // Taking count for each num
		
		while(true) {
		    double num = sc.nextDouble();
		    
		    if(num == 0) {
		        break;
		    }
		    
		    sum = sum + num;
		    count++;

		}
		
		if(count == 0) {
		    System.out.println("No numbers were Entered.");
		} else {
		    double avg = sum / count;
		    System.out.println("Average of the numbers is: " + avg);
		}
	}
}