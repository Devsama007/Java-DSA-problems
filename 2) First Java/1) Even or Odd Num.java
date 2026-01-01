import java.util.Scanner;

public class Main
{
    
    public static boolean isEven(int num) {
        if(num % 2 == 0) {
            return true;
        }
        return false;
    }
    
	public static void main(String[] args) {
	    Scanner sc = new Scanner(System.in);
	    
	    System.out.print("Enter the number: ");
	    int num = sc.nextInt();
	    
		if(isEven(num)) {
		    System.out.println(num + " is an even number");
		} else {
		    System.out.println(num + " is an odd number");
		}
	}
}