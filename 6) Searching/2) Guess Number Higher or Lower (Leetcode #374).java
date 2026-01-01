import java.util.Scanner;

public class Main
{
    // Api already given in problem
    
    // The hidden number to guess (simulates LeetCode's API)
    static int pick = 6;  // you can change this value for testing

    // Simulated API: returns -1, 1, or 0
    static int guess(int num) {
        if (num > pick) return -1;  // too high
        if (num < pick) return 1;   // too low
        return 0;                   // correct
    }
    
    
    //static class
    static int guessNumber(int n) {
        
        int start = 1;
        int end = n;
        
        while(start <= end) {
            
            int mid = start + (end - start) / 2;
            
            int res = guess(mid);
            
            if(res == 0) {
                return mid;
                
            } else if(res == -1) {
                end = mid - 1;
                
            } else {
                start = mid + 1;
            }
        }
        return -1;
    }
    
	public static void main(String[] args) {
	    Scanner sc = new Scanner(System.in);
	    
		System.out.print("Enter range (n): ");
		int n = sc.nextInt();
		
		System.out.print("Enter the number to guess (pick): ");
		pick = sc.nextInt();
		
		System.out.println("Guessed Number: " + guessNumber(n));
	}
}