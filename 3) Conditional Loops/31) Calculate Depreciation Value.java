import java.util.Scanner;

public class Main
{
    
    public static double annualDepreciation(double cost, double sv, double life) {
        return (cost - sv) / life;
    }
    
	public static void main(String[] args) {
	    Scanner sc = new Scanner(System.in);
	    
		System.out.print("Enter cost of the asset: ");
		double cost = sc.nextDouble();
		
		System.out.print("Enter salvage value: ");
		double sv = sc.nextDouble();
		
		System.out.print("Enter useful life in years: ");
		double life = sc.nextDouble();
		
		System.out.println("Annual Depreciation: Rs " + annualDepreciation(cost, sv, life));
	}
}