import java.util.Scanner;
import java.util.ArrayList;
import java.util.Arrays;

public class Main
{
    
    static boolean isPrime(int number) {
        if(number <= 1) {
            return false;
        }
        
        for(int i = 2; i <= Math.sqrt(number); i++) {
            if(number % i == 0) {
                return false;
            }
        }
        return true;
    }
    
    // Storing answer
    static ArrayList<Integer> allPrimes(int n1, int n2) {
        //Array lsit to store all nois.
        
        ArrayList<Integer> result = new ArrayList<>();
        
        //Incase first no, is less than 2
        int noToCheck = Math.max(2, n1);
        
        for(int i = noToCheck; i <= n2; i++) {
            if(isPrime(i)) {
                result.add(i);
            }
        }
        return result;
    }
    
    
	public static void main(String[] args) {
	    Scanner sc = new Scanner(System.in);
	    
		System.out.print("Enter First No: ");
		int n1 = sc.nextInt();
		
		System.out.print("Enter Second No: ");
		int n2 = sc.nextInt();
		
		//Result
		System.out.print("All prime no.s are: " + allPrimes(n1, n2));
	}
}