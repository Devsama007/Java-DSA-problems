import java.util.Scanner;

public class Main
{
    
    public static boolean isLeapYear(int year) {
        
        if(year % 400 == 0) {
            return true;
        } else if(year % 100 == 0) {
            return false;
        } else {
            return year % 4 == 0;
        }
    }
    
	public static void main(String[] args) {
	    Scanner sc = new Scanner(System.in);
	    
		System.out.print("Enter the Year: ");
		
		int year = sc.nextInt();
		
		if(isLeapYear(year)) {
		    System.out.println("Its a Leap Year");
		} else {
		    System.out.println("Its not a Leap Year");
		}
	}
}