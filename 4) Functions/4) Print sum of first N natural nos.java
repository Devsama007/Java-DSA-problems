import java.util.Scanner;

public class Main
{
    static long sumOfAllNatNo(int n) {
        return (n * (n + 1) / 2 );
    }
    
	public static void main(String[] args) {
	    Scanner sc = new Scanner(System.in);
	    
	    System.out.print("Enter value of n: ");
	    int n = sc.nextInt();
	    
		System.out.print("Sum of N natural nos: " + sumOfAllNatNo(n));
	}
}