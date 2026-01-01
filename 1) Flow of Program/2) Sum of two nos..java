import java.util.Scanner;

public class Main
{
    
    public static int sumOfTwo(int a, int b) {
        return a + b;
    }
    
	public static void main(String[] args) {
	    Scanner sc = new Scanner(System.in);
	    
	    System.out.println("Enter two numbers: ");
	    int a = sc.nextInt();
	    int b = sc.nextInt();
	    
		System.out.print("Sum of two nos. is: " + sumOfTwo(a, b));
	}
}