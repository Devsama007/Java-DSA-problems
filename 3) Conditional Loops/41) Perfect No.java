import java.util.Scanner;

public class Main
{
    
    static int perfectNo(int n) {
        int sum = 0;
        
        for(int i = i; i < n; i++) {
            if(n % i == 0) {
                sum = sum + i;
            }
        }
        return sum;
    }
    
	public static void main(String[] args) {
	    Scanner sc = new Scanner(System.in);
	    
		System.out.print("Enter the no: ");
		int n = sc.nextInt();
		
		if(perfectNo(n) == n) {
		    System.out.println(n + " Is a Perfect No.");
		} else {
		    System.out.println(n + " Is not a Perfect No.");
		}
	}
}