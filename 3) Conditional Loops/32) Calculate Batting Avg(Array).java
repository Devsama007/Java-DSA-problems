import java.util.Scanner;

public class Main
{
    
    public static double battingAvg(int n, int[] arr, int ntOut) {
        int out = n - ntOut;
        int sum = 0;
        
        for(int i =  0; i < arr.length; i++) {
            sum = sum + arr[i];
        }
        return (double)sum / out;
    }
    
	public static void main(String[] args) {
	    Scanner sc = new Scanner(System.in);
	    
		System.out.print("No. of Innings played: ");
		int n = sc.nextInt();
		
		System.out.print("Enter Innings: ");
		int[] arr = new int[n];
		
		for(int i = 0; i < n; i++) {
		    arr[i] =  sc.nextInt();
		}
		
		System.out.print("No. of times Not Out: ");
		int ntOut = sc.nextInt();
		
		// answer
		System.out.printf("Batting avg of Batsman: %.2f" , battingAvg(n, arr, ntOut));
	}
}