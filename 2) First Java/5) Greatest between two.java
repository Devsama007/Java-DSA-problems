import java.util.Scanner;

public class Main
{
	public static void main(String[] args) {
	    Scanner sc = new Scanner(System.in);
	    
	    System.out.print("Enter two numbers: ");
	    
	    int a = sc.nextInt();
	    int b = sc.nextInt();
	    
	    int ans = Math.max(a, b);
	    
		System.out.println("Largest between " + a + " and " + b + " is " + ans);
	}
}