import java.util.Scanner;

public class Main
{
    
    public static double battingAvg(double runs, double inn, double ntOut)  {
        double out = inn - ntOut;
        
        return runs / out;
    }
    
	public static void main(String[] args) {
	    Scanner sc = new Scanner(System.in);
	    
		System.out.print("Total Runs scored: ");
		double runs = sc.nextDouble();
		
		System.out.print("Total Innings played: ");
		double inn = sc.nextDouble();
		
		System.out.print("No. of times Not Out: ");
		double ntOut = sc.nextDouble();
		
		System.out.println("Batting Avg of Batsman: " + battingAvg(runs, inn, ntOut));
	}
}