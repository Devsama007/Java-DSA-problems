import java.util.Scanner;

public class Main
{
    
    public static int findHCF(int a, int b) {
        while(b != 0) {
            int temp = b;
            b = a % b;
            a = temp;
        }
        return a;
    }
    
    public static int findLCM (int a, int b) {
        return (a * b) / findHCF(a, b);
    }
    
	public static void main(String[] args) {
	    Scanner sc = new Scanner(System.in);
	    
		System.out.print("Enter two numbers: ");
		int a = sc.nextInt();
		int b = sc.nextInt();
		
		System.out.println("HCF and LCM of two numbers " + a + " and " + b + " are " + findHCF(a, b) + " and " + findLCM(a, b));
	}
}