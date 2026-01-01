import java.util.Scanner;

public class Main
{
    
    public static int subTwoFun(int a, int b) {
        int sum = a + b;
        int mul = a * b;
        
        return mul - sum;
    }
    
	public static void main(String[] args) {
	    Scanner sc = new Scanner(System.in);
	    
		System.out.println("Enter two numbers");
		
		int a = sc.nextInt();
		int b = sc.nextInt();
		
		System.out.println("Ans is: " + subTwoFun(a, b));
	}
}