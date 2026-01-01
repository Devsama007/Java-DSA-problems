import java.util.Scanner;

public class Main
{
    static boolean isPalindrome(int n) {
        int og = n;
        int rev = 0;
        
        while(n > 0) {
            int digit = n % 10;
            
            rev = (rev * 10) + digit;
            n = n / 10;
        }
        if(rev == og) {
            return true;
        }
        return false;
    }
    
	public static void main(String[] args) {
	    Scanner sc = new Scanner(System.in);
	    
		System.out.print("Enter the no: ");
		int n = sc.nextInt();
		
		if(isPalindrome(n)) {
		    System.out.println(n + " is Palindrome");
		} else {
		    System.out.println(n + " is not Palindrome");
		}
	}
}