import java.util.Scanner;

public class Main
{
    
    public static double comPercent(double sales, double cp) {
        return (sales * cp) / 100;
    }
    
	public static void main(String[] args) {
	    Scanner sc = new Scanner(System.in);
	    
		System.out.print("Enter total sales amount: ");
		double sales = sc.nextDouble();
		
		System.out.print("Enter commission percentage: ");
		double cp = sc.nextDouble();
		
		System.out.println("Commission Earned: Rs " + comPercent(sales, cp) );
	}
}