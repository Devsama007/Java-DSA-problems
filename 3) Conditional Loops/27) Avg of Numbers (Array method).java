import java.util.Scanner;

public class Main
{
    
    public static double avgOfAll(int n, double[] arr) {
        double sum = 0;
        
        for(int i = 0; i < arr.length; i++) {
            sum = sum + arr[i];
        }
        return sum / n;
    }
    
	public static void main(String[] args) {
	    Scanner sc = new Scanner(System.in);
	    
		System.out.print("Enter the value of n: ");
		int n = sc.nextInt();
		
		double[] arr = new double[n];
		
		for(int i = 0; i < n; i++) {
		    arr[i] = sc.nextDouble();
		}
		
		System.out.println("Average of all numbers: " + avgOfAll(n, arr));
	}
}